package com.hector.forge.oauthapp.services;

import com.hector.forge.oauthapp.model.Usuario;
import org.springframework.stereotype.Component;

@Component
public interface AuthService {
    Usuario registerOrUpdate(Usuario usuario);
    Usuario findByEmail(String email);
    Usuario saveExtraData(String email, String telefono, String direccion);
    Usuario getUsuarioActual();
}
