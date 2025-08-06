package com.hector.forge.oauthapp.repositories;

import com.hector.forge.oauthapp.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
