package com.hector.forge.oauthapp.services;

import com.hector.forge.oauthapp.model.CarritoItem;

import java.util.List;

public interface CarritoService {
    List<CarritoItem> getItems();
    void addItem(CarritoItem item);
    void removeItem(Long productoId);
    void clear();
}