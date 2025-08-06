package com.hector.forge.oauthapp.controller;

import com.hector.forge.oauthapp.model.CarritoItem;
import com.hector.forge.oauthapp.model.Producto;
import com.hector.forge.oauthapp.repositories.ProductoRepository;
import com.hector.forge.oauthapp.services.CarritoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoRepository productoRepository;
    private final CarritoService carritoService;

    @GetMapping
    public String listarProductos(Model model) {
        model.addAttribute("productos", productoRepository.findAll());
        return "productos";
    }

    @PostMapping("/agregar/{id}")
    public String agregarAlCarrito(@PathVariable Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        CarritoItem item = new CarritoItem();
        item.setProductoId(producto.getId());
        item.setNombreProducto(producto.getNombre());
        item.setPrecio(producto.getPrecio());
        item.setCantidad(1);

        carritoService.addItem(item);

        return "redirect:/productos";
    }

}
