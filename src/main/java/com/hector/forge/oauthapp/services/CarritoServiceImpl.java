package com.hector.forge.oauthapp.services;

import com.hector.forge.oauthapp.model.CarritoItem;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CarritoServiceImpl implements CarritoService {

    private final HttpSession session;
    private static final String SESSION_KEY = "carrito";

    @SuppressWarnings("unchecked")
    private List<CarritoItem> getCarrito() {
        List<CarritoItem> carrito = (List<CarritoItem>) session.getAttribute(SESSION_KEY);
        if (carrito == null) {
            carrito = new ArrayList<>();
            session.setAttribute(SESSION_KEY, carrito);
        }
        return carrito;
    }

    @Override
    public List<CarritoItem> getItems() {
        return getCarrito();
    }

    @Override
    public void addItem(CarritoItem item) {
        List<CarritoItem> carrito = getCarrito();
        for (CarritoItem existing : carrito) {
            if (existing.getProductoId().equals(item.getProductoId())) {
                existing.setCantidad(existing.getCantidad() + item.getCantidad());
                return;
            }
        }

        carrito.add(item);
    }

    @Override
    public void removeItem(Long productoId) {
        List<CarritoItem> carrito = getCarrito();
        Iterator<CarritoItem> iterator = carrito.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getProductoId().equals(productoId)) {
                iterator.remove();
                break;
            }
        }
    }

    @Override
    public void clear() {
        session.removeAttribute(SESSION_KEY);
    }
}
