package com.coderhouse.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coderhouse.dto.AsignacionDeCategoriaAProductoDTO;
import com.coderhouse.models.Producto;
import com.coderhouse.responses.ErrorResponse;
import com.coderhouse.services.ProductoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

	@Autowired
	private ProductoService svc;
	
	@Operation(
            summary = "Obtener todos los productos",
            description = "Devuelve un listado con todos los productos."
    )
    @ApiResponse(responseCode = "200", description = "Listado obtenido con éxito")
	@GetMapping
	public ResponseEntity<List<Producto>> getAllProductos(){
		try {
			List<Producto> productos = svc.findAll();
			return ResponseEntity.ok(productos); // 200
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build(); // 500 
		}
	} 
	
	@Operation(
            summary = "Obtener producto por ID",
            description = "Devuelve el producto con el ID solicitado."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Producto encontrado"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
	@GetMapping("/{productoId}")
	public ResponseEntity<Producto> getProductoById(@PathVariable Long productoId) {
		try {
			Producto producto = svc.findById(productoId);
			return ResponseEntity.ok(producto); // 200
		} catch ( IllegalArgumentException e ) {
			return ResponseEntity.notFound().build(); // 404
		} catch ( Exception e ) {
			return ResponseEntity.internalServerError().build(); // 500 
		}
		
	}
	
	@Operation(
            summary = "Crear nuevo producto",
            description = "Crea un nuevo producto especificando los datos en el body."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Producto creado"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
	@PostMapping ("/create")
	public ResponseEntity<?> createProducto(@RequestBody Producto producto) {
		try {
			Producto productoCreado = svc.save(producto);
			return ResponseEntity.status(HttpStatus.CREATED).body(productoCreado); // 201
		} catch (IllegalStateException e) {
			ErrorResponse error = new ErrorResponse("Conflicto", e.getMessage());
			return ResponseEntity.status(HttpStatus.CONFLICT).body(error); // 409
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build(); // 500 
		}
	}
	
	@Operation(
            summary = "Actualizar un producto",
            description = "Actualiza un producto existente según su ID."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Producto actualizado"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
	@PutMapping("/{productoId}")
	public ResponseEntity<Producto> updateProductoById(
			@PathVariable Long productoId, @RequestBody Producto productoActualizado) {
		try {
			Producto producto = svc.update(productoId, productoActualizado);
			return ResponseEntity.ok(producto); // 200
		} catch ( IllegalArgumentException e ) {
			return ResponseEntity.notFound().build(); // 404
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build(); // 500 
		}
	}
	
	@Operation(
            summary = "Eliminar producto",
            description = "Elimina un producto según su ID."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Producto eliminado"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
	@DeleteMapping("/{productoId}")
	public ResponseEntity<Void> deleteProductoById(@PathVariable Long productoId){
		try {
			svc.deleteById(productoId);
			return ResponseEntity.noContent().build(); // 204
		} catch ( IllegalArgumentException e ) {
			return ResponseEntity.notFound().build(); // 404
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build(); // 500
		}
	}
	
	@PostMapping("/asignar-categoria")
	public ResponseEntity<?> asignarCategoriaAProducto(@RequestBody AsignacionDeCategoriaAProductoDTO dto){
		if (dto.getProductoId() == null || dto.getCategoriaId() == null) {
			return ResponseEntity.badRequest().body("El parametro ID no puede ser Null");
		}
		
		try {
			Producto productoActualizado = svc.asignarCategoriaAUnProducto(
					dto.getProductoId(),
					dto.getCategoriaId()
					);
			return ResponseEntity.ok(productoActualizado); //200
		} catch ( IllegalArgumentException e ) {
			ErrorResponse error = new ErrorResponse("Error 404", e.getMessage());
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error); // 404
		} catch (IllegalStateException e) {
			ErrorResponse error = new ErrorResponse("Conflicto", e.getMessage());
			return ResponseEntity.status(HttpStatus.CONFLICT).body(error); // 409
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build(); // 500 
		}
		
	}
	
}
