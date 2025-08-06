package com.hector.forge.oauthapp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarritoItem {
    private Long productoId;
    private String nombreProducto;
    private double precio;
    private int cantidad;
}