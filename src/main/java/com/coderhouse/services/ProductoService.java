package com.coderhouse.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coderhouse.interfaces.CRUDInterface;
import com.coderhouse.models.Categoria;
import com.coderhouse.models.Producto;
import com.coderhouse.repositories.CategoriaRepository;
import com.coderhouse.repositories.ProductoRepository;

import jakarta.transaction.Transactional;

@Service
public class ProductoService implements CRUDInterface<Producto, Long> {

	@Autowired
	private ProductoRepository repo;
	
	@Autowired
	private CategoriaRepository repoCategoria;
	
	@Override
	public List<Producto> findAll() {
		return repo.findAll();
	}

	@Override
	public Producto findById(Long id) {
		return repo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));
	}

	@Override
	@Transactional
	public Producto save(Producto productoNuevo) {
		if(productoNuevo.getNombre() != null && repo.existsByNombre(productoNuevo.getNombre())) {
			throw new IllegalStateException("El Producto con este nombre ya existe");
		}
		if(productoNuevo.getPrecio() != 0 && repo.existsByPrecio(productoNuevo.getPrecio())) {
			throw new IllegalStateException("El Producto con este precio ya existe");
		}
		if(productoNuevo.getStock() != 0 && repo.existsByStock(productoNuevo.getStock())) {
			throw new IllegalStateException("El Producto con esta cantidad de Stock ya existe");
		}
		return repo.save(productoNuevo);
	}

	@Override
	@Transactional
	public Producto update(Long id, Producto productoActualizado) {
		Producto producto = findById(id);
		
		if(productoActualizado.getNombre() != null && !productoActualizado.getNombre().isEmpty()) {
			producto.setNombre(productoActualizado.getNombre());
		}
		if(productoActualizado.getPrecio() != 0) {
			producto.setPrecio(productoActualizado.getPrecio());
		}
		if(productoActualizado.getStock() != 0) {
			producto.setStock(productoActualizado.getStock());
		}
		
		return repo.save(producto);
	}

	@Override
	public void deleteById(Long id) {
		if(!repo.existsById(id)) {
			throw new IllegalArgumentException("Producto no encontrado");
		}
		repo.deleteById(id);
	}
	
	@Transactional
	public Producto asignarCategoriaAUnProducto(Long productoId, Long categoriaId) {
		
		Producto producto = repo.findById(productoId)
				.orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));
		
		Categoria categoria = repoCategoria.findById(categoriaId)
				.orElseThrow(() -> new IllegalArgumentException("Categoria no encontrada"));
		
		if (producto.getCategoria() != null && producto.getCategoria().getId().equals(categoriaId)) {
		throw new IllegalStateException("El producto ya tiene esta categoria asignada");
		} 
		
		producto.setCategoria(categoria);
		
		return repo.save(producto);
	}

}
