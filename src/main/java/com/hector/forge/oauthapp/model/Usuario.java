package com.hector.forge.oauthapp.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String providerId; // Este ID es el que nos proporciona Google
    private String nombre;
    private String email;
    private String foto;

    private String telefono;
    private String direccion;

    @Enumerated(EnumType.STRING)
    private Rol rol;

    private boolean activo;
    private Boolean datosCompletos;
}