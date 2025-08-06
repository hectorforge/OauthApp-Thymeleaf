package com.hector.forge.oauthapp.services;

import com.hector.forge.oauthapp.model.CarritoItem;
import com.hector.forge.oauthapp.model.Venta;

import java.util.List;

public interface VentaService {
    Venta procesarVenta(List<CarritoItem> carrito);
}
