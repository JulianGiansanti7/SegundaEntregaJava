package com.coderhouse.services;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.coderhouse.dto.ComprobanteRequest;
import com.coderhouse.dto.ComprobanteResponse;
import com.coderhouse.models.Cliente;
import com.coderhouse.models.Comprobante;
import com.coderhouse.models.LineaComprobante;
import com.coderhouse.models.Producto;
import com.coderhouse.repositories.ClienteRepository;
import com.coderhouse.repositories.ComprobanteRepository;
import com.coderhouse.repositories.ProductoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

@Service
public class ComprobanteService {

    @Autowired private ClienteRepository clienteRepo;
    @Autowired private ProductoRepository productoRepo;
    @Autowired private ComprobanteRepository comprobanteRepo;

    private static final String WORLD_CLOCK_URL = "http://worldclockapi.com/api/json/utc/now";

    @Transactional
    public ComprobanteResponse crearComprobante(ComprobanteRequest req) {
        List<String> errores = new ArrayList<>();

        if (req.getCliente() == null || req.getCliente().getClienteid() == null) {
            errores.add("Cliente no informado");
            return buildErrorResponse(null, errores);
        }

        
        try {
           Cliente cliente = clienteRepo.findById(req.getCliente().getClienteid())
                    .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado con id: " + req.getCliente().getClienteid()));
        } catch (IllegalArgumentException e) {
            errores.add(e.getMessage());
            return buildErrorResponse(null, errores);
        }

        if (req.getLineas() == null || req.getLineas().isEmpty()) {
            errores.add("No se informaron lineas de venta");
            return buildErrorResponse(null, errores);
        }

        List<LineaComprobante> lineasGuardadas = new ArrayList<>();
        double precioTotal = 0.0;
        int cantidadTotal = 0;

        for (ComprobanteRequest.LineaRequest lineaReq : req.getLineas()) {
            if (lineaReq == null || lineaReq.getProducto() == null || lineaReq.getProducto().getProductoid() == null) {
                errores.add("Linea con producto inválido");
                continue;
            }
            Integer cantidad = lineaReq.getCantidad() == null ? 0 : lineaReq.getCantidad();
            if (cantidad <= 0) {
                errores.add("Cantidad inválida para producto id: " + lineaReq.getProducto().getProductoid());
                continue;
            }

            Producto producto = productoRepo.findById(lineaReq.getProducto().getProductoid())
                    .orElse(null);
            if (producto == null) {
                errores.add("Producto no existe con id: " + lineaReq.getProducto().getProductoid());
                continue;
            }

            if (producto.getStock() < cantidad) {
                errores.add("Stock insuficiente para producto id: " + producto.getId() + ". Stock actual: " + producto.getStock() + ", solicitado: " + cantidad);
                continue;
            }

          
            LineaComprobante linea = new LineaComprobante();
            linea.setCantidad(cantidad);
            linea.setPrecioUnitario((double) producto.getPrecio());
            linea.setProducto(producto);

        
            precioTotal += linea.getPrecioUnitario() * cantidad;
            cantidadTotal += cantidad;

            lineasGuardadas.add(linea);
        }

        
        if (!errores.isEmpty()) {
            return buildErrorResponse(null, errores);
        }

        
        for (LineaComprobante linea : lineasGuardadas) {
            Producto producto = linea.getProducto();
            producto.setStock(producto.getStock() - linea.getCantidad());
            productoRepo.save(producto);
        }

       
        String fechaVenta = obtenerFechaDesdeWorldClockConFallback();

        
        Comprobante comprobante = new Comprobante();
        comprobante.setFecha(fechaVenta);
        comprobante.setTotal(precioTotal);
        comprobante.setCantidadTotal(cantidadTotal);

        
        for (LineaComprobante linea : lineasGuardadas) {
            linea.setComprobante(comprobante);
            comprobante.getLineas().add(linea);
        }

        Comprobante comprobanteGuardado = comprobanteRepo.save(comprobante);

    
        ComprobanteResponse resp = new ComprobanteResponse();
        resp.setComprobanteId(comprobanteGuardado.getId());
        resp.setFecha(comprobanteGuardado.getFecha());
        resp.setCantidadTotal(comprobanteGuardado.getCantidadTotal());
        resp.setPrecioTotal(comprobanteGuardado.getTotal());
        resp.setErrores(null);

        return resp;
    }

    private ComprobanteResponse buildErrorResponse(Long id, List<String> errores) {
        ComprobanteResponse r = new ComprobanteResponse();
        r.setComprobanteId(id);
        r.setErrores(errores);
        r.setCantidadTotal(0);
        r.setPrecioTotal(0.0);
        r.setFecha(null);
        return r;
    }

    private String obtenerFechaDesdeWorldClockConFallback() {
        try {
            RestTemplate rest = new RestTemplate();
            @SuppressWarnings("unchecked")
            java.util.Map<String, Object> map = rest.getForObject(WORLD_CLOCK_URL, java.util.Map.class);
            if (map != null && map.containsKey("currentDateTime")) {
                return map.get("currentDateTime").toString();
            }
        } catch (Exception e) {
        	
        }
        return new Date().toString();
    }
}
