package com.coderhouse.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coderhouse.dto.CompraClienteDTO;
import com.coderhouse.interfaces.CRUDInterface;
import com.coderhouse.models.Cliente;
import com.coderhouse.models.Producto;
import com.coderhouse.models.Venta;
import com.coderhouse.repositories.ClienteRepository;
import com.coderhouse.repositories.ProductoRepository;
import com.coderhouse.repositories.VentaRepository;

import jakarta.transaction.Transactional;

@Service
public class ClienteService implements CRUDInterface<Cliente, Long> {

    @Autowired
    private ClienteRepository repo;

    @Autowired
    private ProductoRepository productoRepo;

    @Autowired
    private VentaRepository ventaRepo;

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
        if (nuevoCliente.getTel() != 0 && repo.existsByTel(nuevoCliente.getTel())) {
            throw new IllegalStateException("Este Teléfono ya existe");
        }
        if (nuevoCliente.getEmail() != null && !nuevoCliente.getEmail().isEmpty()
                && repo.existsByEmail(nuevoCliente.getEmail())) {
            throw new IllegalStateException("Este Email ya existe");
        }
        return repo.save(nuevoCliente);
    }

    @Override
    @Transactional
    public Cliente update(Long id, Cliente clienteActualizado) {
        Cliente cliente = findById(id);

        if (clienteActualizado.getNombre() != null && !clienteActualizado.getNombre().isEmpty()) {
            cliente.setNombre(clienteActualizado.getNombre());
        }

        if (clienteActualizado.getApellido() != null && !clienteActualizado.getApellido().isEmpty()) {
            cliente.setApellido(clienteActualizado.getApellido());
        }

        if (clienteActualizado.getTel() != 0) {
            cliente.setTel(clienteActualizado.getTel());
        }

        if (clienteActualizado.getEmail() != null && !clienteActualizado.getEmail().isEmpty()) {
            cliente.setEmail(clienteActualizado.getEmail());
        }

        return repo.save(cliente);
    }

    @Override
    public void deleteById(Long id) {
        if (!repo.existsById(id)) {
            throw new IllegalArgumentException("Cliente no encontrado");
        }
        repo.deleteById(id);
    }

    @Transactional
    public Venta compraCliente(CompraClienteDTO dto) {

        Cliente cliente = repo.findById(dto.getClienteId())
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));

        List<Producto> productos = productoRepo.findAllById(dto.getProductosIds());

        if (productos.isEmpty()) {
            throw new IllegalArgumentException("Productos no encontrados");
        }

        Venta venta = new Venta();
        venta.setCliente(cliente);
        venta.setProductos(productos);
        venta.setFecha(LocalDateTime.now());

        return ventaRepo.save(venta);
    }
}
