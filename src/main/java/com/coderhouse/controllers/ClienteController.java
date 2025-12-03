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

import com.coderhouse.dto.CompraClienteDTO;
import com.coderhouse.models.Cliente;
import com.coderhouse.models.Venta;
import com.coderhouse.responses.ErrorResponse;
import com.coderhouse.services.ClienteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/clientes")
@Tag(name = "Gestion de Clientes", description = "Endpoints para gestionar Clientes")
public class ClienteController {

	@Autowired
	private ClienteService clienteService;
	
	@Operation(summary = "Obtener la lista de Todos los Clientes")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Lista de Clientes obtenida correctamente", content = {
					@Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = Cliente.class)))}),
			@ApiResponse(responseCode = "500", description = "Error Interno de Servidor", content = @Content(
					mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
		})
	@GetMapping
	public ResponseEntity<List<Cliente>> getAllCliente(){
		try {
			List<Cliente> cliente = clienteService.findAll();
			return ResponseEntity.ok(cliente); // Code 200
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build(); // 500 
		}
	} 
	
	@Operation(summary = "Obtener un Cliente por su ID")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Cliente encontrado correctamente", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = Cliente.class))}),
			@ApiResponse(responseCode = "404", description = "Error al Obtener el Cliente", content = @Content(
					mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
			@ApiResponse(responseCode = "500", description = "Error Interno de Servidor", content = @Content(
					mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
		})
	@GetMapping("/{clienteId}")
	public ResponseEntity<Cliente> getClienteById(@PathVariable Long clienteId) {
		try {
			Cliente cliente = clienteService.findById(clienteId);
			return ResponseEntity.ok(cliente); // 200
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build(); // 404
		} catch ( Exception e ) {
			return ResponseEntity.internalServerError().build(); // 500
		}
		
	}
	
	@Operation(summary = "Crear un Cliente")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "201", description = "Cliente creado correctamente", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = Cliente.class))}),
			@ApiResponse(responseCode = "409", description = "Error al intentar crear el Cliente - CONFLICT", content = @Content(
					mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
			@ApiResponse(responseCode = "500", description = "Error Interno de Servidor", content = @Content(
					mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
		})
	@PostMapping ("/create")
	@io.swagger.v3.oas.annotations.parameters.RequestBody(
			description = "Datos del cliente a crear",
			required = true,
			content = @Content(
					mediaType = "application/json",
					examples = @ExampleObject(
							name = "Cliente inicial",
							value = "{\"nombre\":\"Julian\",\"apellido\":\"Giansanti\",\"email\":jg@email.com,\"telefono\":\"1233456711\"}"
					),
					schema = @Schema(implementation = Cliente.class)
			)
	)
	public ResponseEntity<?> createCliente(@RequestBody Cliente cliente) {
		try {
			Cliente clienteCreado = clienteService.save(cliente);
			return ResponseEntity.status(HttpStatus.CREATED).body(clienteCreado); // 201
		} catch (IllegalStateException e) {
			ErrorResponse error = new ErrorResponse("Conflicto", e.getMessage());
			return ResponseEntity.status(HttpStatus.CONFLICT).body(error); // 409
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build(); // 500 
		}
	}
	
	@Operation(summary = "Actualizar un Cliente por su ID")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Cliente actualizado correctamente", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = Cliente.class))}),
			@ApiResponse(responseCode = "404", description = "Error al obtener el Cliente", content = @Content(
					mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
			@ApiResponse(responseCode = "500", description = "Error Interno de Servidor", content = @Content(
					mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
		})
	@PutMapping("/{clienteId}")
	@io.swagger.v3.oas.annotations.parameters.RequestBody(
			description = "Datos del Cliente a actualizar",
			required = true,
			content = @Content(
					mediaType = "application/json",
					examples = @ExampleObject(
							name = "Actualizacion de cliente",
							value = "{\"nombre\":\"Julian\",\"apellido\":\"Giansanti\",\"email\":jg@email.com,\"telefono\":\"1233456711\"}"
					),
					schema = @Schema(implementation = Cliente.class)
			)
			)
	public ResponseEntity<Cliente> updateClienteById(
			@PathVariable Long clienteId, @RequestBody Cliente clienteActualizado){
		
		try {
			Cliente cliente = clienteService.update(clienteId, clienteActualizado);
			return ResponseEntity.ok(cliente);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build(); // 404
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build(); // 500 
		}
	}
	
	@Operation(summary = "Eliminar un Cliente por su ID")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "204", description = "Cliente eliminado correctamente", content = {
					@Content()}),
			@ApiResponse(responseCode = "404", description = "Error al obtener el Cliente", content = @Content(
					mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
			@ApiResponse(responseCode = "500", description = "Error Interno de Servidor", content = @Content(
					mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
		})
	@DeleteMapping("/{clienteId}")
	public ResponseEntity<Void> deleteClienteById(@PathVariable Long clienteId){
		
		try {
			clienteService.deleteById(clienteId);
			return ResponseEntity.noContent().build(); // 204
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build(); // 404
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build(); // 500 
		}
	}
	@Operation(summary = "Compra de productos de los Clientes")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "El Cliente hizo una compra correctamente", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = Cliente.class))}),
			@ApiResponse(responseCode = "404", description = "Error al obtener el Alumno", content = @Content(
					mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
			@ApiResponse(responseCode = "409", description = "Error en la compra del cliente, hay un conflicto con los datos", 
				content = @Content(
					mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
			@ApiResponse(responseCode = "500", description = "Error Interno de Servidor", content = @Content(
					mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
		})
	@PostMapping("/comprar")
	public ResponseEntity<?> compraCliente(@RequestBody CompraClienteDTO dto) {
	    try {
	        Venta venta = clienteService.compraCliente(dto);
	        return ResponseEntity.ok(venta);

	    } catch (IllegalArgumentException e) {
	        ErrorResponse error = new ErrorResponse("Error 404", e.getMessage());
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);

	    } catch (Exception e) {
	        return ResponseEntity.internalServerError()
	                .body(new ErrorResponse("Error", "Error interno del servidor"));
	    }
	}
}
