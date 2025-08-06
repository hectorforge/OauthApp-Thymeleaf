package com.hector.forge.oauthapp.seeder;

import com.hector.forge.oauthapp.model.Producto;
import com.hector.forge.oauthapp.repositories.ProductoRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder {

    private final ProductoRepository productoRepository;

    @PostConstruct
    public void seedData() {
        if (productoRepository.count() == 0) {
            List<Producto> productos = List.of(
                    Producto.builder().nombre("Laptop").precio(1500.00).stock(10).build(),
                    Producto.builder().nombre("Mouse").precio(25.99).stock(50).build(),
                    Producto.builder().nombre("Teclado").precio(45.00).stock(30).build(),
                    Producto.builder().nombre("Monitor").precio(300.00).stock(20).build()
            );

            productoRepository.saveAll(productos);
            System.out.println("🟢 Datos de productos insertados correctamente.");
        } else {
            System.out.println("🟡 Productos ya existentes. No se insertaron datos.");
        }
    }
}