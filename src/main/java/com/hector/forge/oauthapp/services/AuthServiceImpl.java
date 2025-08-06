package com.hector.forge.oauthapp.services;

import com.hector.forge.oauthapp.model.Usuario;
import com.hector.forge.oauthapp.repositories.UsuarioRepository;
import com.hector.forge.oauthapp.security.CustomOidcUser;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UsuarioRepository usuarioRepository;

    @Override
    @Transactional
    public Usuario registerOrUpdate(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @Override
    public Usuario findByEmail(String email) {
        return usuarioRepository.findByEmail(email).orElse(null);
    }

    @Override
    @Transactional
    public Usuario saveExtraData(String email, String telefono, String direccion) {
        Usuario u = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        u.setTelefono(telefono);
        u.setDireccion(direccion);
        u.setDatosCompletos(true);
        return usuarioRepository.save(u);
    }

    @Override
    public Usuario getUsuarioActual() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getPrincipal() instanceof CustomOidcUser customUser) {
            return customUser.getUsuario();
        }
        return null;
    }
}