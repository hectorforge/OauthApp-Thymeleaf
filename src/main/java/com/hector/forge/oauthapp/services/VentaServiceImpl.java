package com.hector.forge.oauthapp.services;

import com.hector.forge.oauthapp.model.*;
import com.hector.forge.oauthapp.repositories.ProductoRepository;
import com.hector.forge.oauthapp.repositories.VentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VentaServiceImpl implements VentaService {

    private final VentaRepository ventaRepository;
    private final ProductoRepository productoRepository;
    private final AuthService authService;

    @Override
    @Transactional
    public Venta procesarVenta(List<CarritoItem> carrito) {
        Usuario usuario = authService.getUsuarioActual();
        if (usuario == null) {
            throw new RuntimeException("Usuario no autenticado");
        }

        if (carrito == null || carrito.isEmpty()) {
            throw new RuntimeException("El carrito no puede estar vacío");
        }

        double total = 0.0;
        List<DetalleVenta> detalles = new ArrayList<>();

        Venta venta = Venta.builder()
                .fecha(LocalDateTime.now())
                .usuario(usuario)
                .build();

        for (CarritoItem item : carrito) {
            Producto producto = productoRepository.findById(item.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto con ID " + item.getProductoId() + " no encontrado"));

            if (item.getCantidad() <= 0) {
                throw new RuntimeException("Cantidad inválida para el producto: " + producto.getNombre());
            }

            if (producto.getStock() < item.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para el producto: " + producto.getNombre());
            }

            producto.setStock(producto.getStock() - item.getCantidad());
            productoRepository.save(producto);

            double subtotal = item.getPrecio() * item.getCantidad();
            total += subtotal;

            DetalleVenta detalle = DetalleVenta.builder()
                    .producto(producto)
                    .cantidad(item.getCantidad())
                    .precioUnitario(item.getPrecio())
                    .venta(venta)
                    .build();

            detalles.add(detalle);
        }

        venta.setTotal(total);
        venta.setDetalles(detalles);

        return ventaRepository.save(venta);
    }
}
