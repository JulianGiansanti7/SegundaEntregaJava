package com.coderhouse.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coderhouse.dto.CompraClienteDTO;
import com.coderhouse.interfaces.CRUDInterface;
import com.coderhouse.models.Cliente;
import com.coderhouse.models.Producto;
import com.coderhouse.repositories.ClienteRepository;
import com.coderhouse.repositories.ProductoRepository;

import jakarta.transaction.Transactional;

@Service
public class ClienteService implements CRUDInterface<Cliente, Long> {

	@Autowired
	private ClienteRepository repo;
	
	@Autowired
	private ProductoRepository productoRepo;
	
	@Override
	public List<Cliente> findAll() {
		return repo.findAll();
	}

	@Override
	public Cliente findById(Long id) {
		return repo.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));
	}

	@Override
	@Transactional
	public Cliente save(Cliente nuevoCliente) {
		if(nuevoCliente.getTel() != 0 && repo.existsByTel(nuevoCliente.getTel())) {
			throw new IllegalStateException("Este Telefono ya existe");
		}
		if(nuevoCliente.getEmail() != null && !nuevoCliente.getEmail().isEmpty()  && repo.existsByEmail(nuevoCliente.getEmail())) {
			throw new IllegalStateException("Este Email ya existe");
		}
		return repo.save(nuevoCliente);
	}

	@Override
	@Transactional
	public Cliente update(Long id, Cliente clienteActualizado) {
		
		Cliente cliente = findById(id);
		
		if(clienteActualizado.getNombre() != null && !clienteActualizado.getNombre().isEmpty()) {
			cliente.setNombre(clienteActualizado.getNombre());
		}
		
		if(clienteActualizado.getApellido() != null && !clienteActualizado.getApellido().isEmpty()) {
			cliente.setApellido(clienteActualizado.getApellido());
		}
		
		if(clienteActualizado.getTel() != 0 ) {
			cliente.setTel(clienteActualizado.getTel());
		}
		
		if(clienteActualizado.getEmail() != null && !clienteActualizado.getEmail().isEmpty() ) {
			cliente.setEmail(clienteActualizado.getEmail());
		}
		
		return repo.save(cliente);
	}

	@Override
	public void deleteById(Long id) {
		if(!repo.existsById(id)) {
			throw new IllegalArgumentException("Cliente no encontrado");
		}
		repo.deleteById(id);
	}
	
	@Transactional
	public Cliente compraCliente(CompraClienteDTO dto) {
		Cliente cliente = findById(dto.getClienteId());
		
		for (Long productoId : dto.getProductosIds()) {
			Producto producto = productoRepo.findById(productoId)
					.orElseThrow(() -> new IllegalArgumentException("El Producto con ID: " + productoId  + ", no existe"));
			
			
			cliente.getProductos().add(producto);
			producto.getClientes().add(cliente);
			
			productoRepo.save(producto);
		}
		
		 return repo.save(cliente);
	}

}
