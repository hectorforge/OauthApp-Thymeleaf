package com.hector.forge.oauthapp.controller;

import com.hector.forge.oauthapp.model.CarritoItem;
import com.hector.forge.oauthapp.services.CarritoService;
import com.hector.forge.oauthapp.services.VentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class VentaController {

    private final CarritoService carritoService;
    private final VentaService ventaService;

    @PostMapping("/checkout")
    public String procesarCompra() {
        List<CarritoItem> carrito = carritoService.getItems();
        if (carrito.isEmpty()) {
            return "redirect:/carrito";
        }
        ventaService.procesarVenta(carrito);
        carritoService.clear();
        return "redirect:/perfil";
    }
}
