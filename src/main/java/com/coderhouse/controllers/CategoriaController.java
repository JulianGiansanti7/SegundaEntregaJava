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

import com.coderhouse.models.Categoria;
import com.coderhouse.responses.ErrorResponse;
import com.coderhouse.services.CategoriaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/categoria")
public class CategoriaController {

	@Autowired
	private CategoriaService svc;
	
	@Operation(
            summary = "Obtener todas las categorías",
            description = "Devuelve una lista con todas las categorías existentes."
    )
    @ApiResponse(responseCode = "200", description = "Listado devuelto con éxito")
	@GetMapping
	public ResponseEntity<List<Categoria>> getAllCategorias(){
		try {
			List<Categoria> categorias = svc.findAll();
			return ResponseEntity.ok(categorias); // 200
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build(); // 500 
		}
	}
	
	 @Operation(
	            summary = "Obtener una categoría por ID",
	            description = "Devuelve la categoría correspondiente al ID indicado."
	    )
	    @ApiResponses({
	            @ApiResponse(responseCode = "200", description = "Categoría encontrada"),
	            @ApiResponse(responseCode = "404", description = "No existe la categoría")
	    })
	@GetMapping("/{categoriaId}")
	public ResponseEntity<Categoria> getCategoriaById(@PathVariable Long categoriaId){
		try {
			Categoria categoria = svc.findById(categoriaId);
			return ResponseEntity.ok(categoria); // 200
		} catch ( IllegalArgumentException e ) {
			return ResponseEntity.notFound().build(); // 404
		} catch ( Exception e ) {
			return ResponseEntity.internalServerError().build(); // 500 
		}
	}
	
	 @Operation(
	            summary = "Crear nueva categoría",
	            description = "Permite crear una nueva categoría enviando los datos en el body."
	    )
	    @ApiResponses({
	            @ApiResponse(responseCode = "201", description = "Categoría creada"),
	            @ApiResponse(responseCode = "400", description = "Datos inválidos")
	    })
	@PostMapping ("/create")
	public ResponseEntity<?> createCategoria(@RequestBody Categoria categoria) {
		try {
			Categoria categoriaCreada = svc.save(categoria);
			return ResponseEntity.status(HttpStatus.CREATED).body(categoriaCreada); // 201
		} catch (IllegalStateException e) {
			ErrorResponse error = new ErrorResponse("Conflicto", e.getMessage());
			return ResponseEntity.status(HttpStatus.CONFLICT).body(error); // 409
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build(); // 500
		}
	}
	
	 @Operation(
	            summary = "Actualizar una categoría existente",
	            description = "Actualiza una categoría identificada por su ID."
	    )
	    @ApiResponses({
	            @ApiResponse(responseCode = "200", description = "Categoría actualizada"),
	            @ApiResponse(responseCode = "404", description = "No existe la categoría")
	    })
	@PutMapping("/{categoriaId}")
	public ResponseEntity<Categoria> updateCategoriaById(
			@PathVariable Long categoriaId, @RequestBody Categoria categoriaActualizada){
		try {
			Categoria categoria = svc.update(categoriaId, categoriaActualizada);
			return ResponseEntity.ok(categoria); // 200
		} catch ( IllegalArgumentException e ) {
			return ResponseEntity.notFound().build(); // 404
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build(); // 500 
		}
	}
	
	 @Operation(
	            summary = "Eliminar una categoría",
	            description = "Elimina una categoría por su ID."
	    )
	    @ApiResponses({
	            @ApiResponse(responseCode = "204", description = "Categoría eliminada"),
	            @ApiResponse(responseCode = "404", description = "No existe la categoría")
	    })
	@DeleteMapping("/{categoriaId}")
	public ResponseEntity<Void> deleteCategoriaById(@PathVariable Long categoriaId){
		try {
			svc.deleteById(categoriaId);
			return ResponseEntity.noContent().build(); // 204
		} catch ( IllegalArgumentException e ) {
			return ResponseEntity.notFound().build(); // 404
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build(); // 500 
		}
	}
}
