package com.tiendatech.tiendatech_api.repository;

import com.tiendatech.tiendatech_api.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}