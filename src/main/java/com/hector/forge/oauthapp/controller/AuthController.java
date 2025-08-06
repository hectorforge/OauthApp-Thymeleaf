package com.hector.forge.oauthapp.controller;

import com.hector.forge.oauthapp.model.Usuario;
import com.hector.forge.oauthapp.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.Field;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/perfil")
    public String perfil(Model model) {
        Usuario usuario = authService.getUsuarioActual();

        System.out.println("Entro a perfil");
        System.out.println(usuario);

        try {
            Field[] fields = usuario.getClass().getDeclaredFields();
            for (Field field : fields) {
                field.setAccessible(true);
                Object value = field.get(usuario);
                System.out.println(field.getName() + ": " + value);
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }

        model.addAttribute("usuario", usuario);
        return "perfil";
    }

    @GetMapping("/dash")
    public String dashboard(Model model) {
        Usuario usuario = authService.getUsuarioActual();
        model.addAttribute("usuario", usuario);
        return "dashboard";
    }

    @GetMapping("/perfil-pers")
    public ResponseEntity<?> perfilPersonalizado() {
        Usuario usuario = authService.getUsuarioActual();
        if (usuario != null) {
            return ResponseEntity.ok(usuario);
        }
        return ResponseEntity.badRequest().body("No es un usuario OIDC personalizado");
    }

    @GetMapping("/registro-extra")
    public String registroExtra() {
        return "registro-extra";
    }

    @PostMapping("/guardar-datos-extra")
    public String guardarDatosExtra(@RequestParam String telefono,
                                    @RequestParam String direccion) {
        Usuario usuario = authService.getUsuarioActual();
        if (usuario != null) {
            authService.saveExtraData(usuario.getEmail(), telefono, direccion);
        }
        return "redirect:/perfil";
    }
}