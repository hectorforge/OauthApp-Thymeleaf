package com.hector.forge.oauthapp.security;

import com.hector.forge.oauthapp.model.Usuario;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.core.oidc.OidcIdToken;
import org.springframework.security.oauth2.core.oidc.OidcUserInfo;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;

import java.util.Collection;

public class CustomOidcUser extends DefaultOidcUser {

    private final Usuario usuario;

    public CustomOidcUser(Collection<? extends GrantedAuthority> authorities,
                          OidcIdToken idToken,
                          OidcUserInfo userInfo,
                          Usuario usuario) {
        super(authorities, idToken, userInfo);
        this.usuario = usuario;
    }

    public Usuario getUsuario() {
        return usuario;
    }
}