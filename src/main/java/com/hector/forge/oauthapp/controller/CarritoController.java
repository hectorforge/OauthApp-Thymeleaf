package com.hector.forge.oauthapp.controller;

import com.hector.forge.oauthapp.model.CarritoItem;
import com.hector.forge.oauthapp.services.CarritoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/carrito")
@RequiredArgsConstructor
public class CarritoController {

    private final CarritoService carritoService;

    @GetMapping
    public String verCarrito(Model model) {
        model.addAttribute("items", carritoService.getItems());
        return "carrito";
    }

    @PostMapping("/agregar")
    public String agregarProducto(@RequestParam Long productoId,
                                  @RequestParam String nombre,
                                  @RequestParam double precio,
                                  @RequestParam(defaultValue = "1") int cantidad) {
        carritoService.addItem(new CarritoItem(productoId, nombre, precio, cantidad));
        return "redirect:/carrito";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminarProducto(@PathVariable Long id) {
        carritoService.removeItem(id);
        return "redirect:/carrito";
    }

    @PostMapping("/vaciar")
    public String vaciarCarrito() {
        carritoService.clear();
        return "redirect:/carrito";
    }
}