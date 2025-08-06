package com.hector.forge.oauthapp.security;

import com.hector.forge.oauthapp.model.Rol;
import com.hector.forge.oauthapp.model.Usuario;
import com.hector.forge.oauthapp.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CustomOidcUserService extends OidcUserService {

    private final AuthService authService;

    @Override
    public OidcUser loadUser(OidcUserRequest userRequest) throws OAuth2AuthenticationException {
        OidcUser oidcUser = super.loadUser(userRequest);
        Map<String, Object> atributos = oidcUser.getClaims();
        String email = (String) atributos.get("email");

        if (email == null) {
            throw new RuntimeException("No se recibio email del proveedor OIDC");
        }

        Usuario usuario = authService.findByEmail(email);

        if (usuario == null) {
            usuario = Usuario.builder()
                    .providerId(oidcUser.getSubject())
                    .nombre((String) atributos.get("name"))
                    .email(email)
                    .foto((String) atributos.get("picture"))
                    .rol(Rol.ROLE_USER)
                    .activo(true)
                    .datosCompletos(false)
                    .build();
        } else {
            usuario.setNombre((String) atributos.get("name"));
            usuario.setFoto((String) atributos.get("picture"));
        }

        authService.registerOrUpdate(usuario);

        List<GrantedAuthority> authorities = List.of(
                new SimpleGrantedAuthority(usuario.getRol().name())
        );

        return new CustomOidcUser(
                authorities,
                oidcUser.getIdToken(),
                oidcUser.getUserInfo(),
                usuario
        );
    }
}