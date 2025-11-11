package com.coderhouse.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coderhouse.models.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

	boolean existsByNombre(String nombre);
	boolean existsByStock(int stock);
	boolean existsByPrecio(int precio);
}
