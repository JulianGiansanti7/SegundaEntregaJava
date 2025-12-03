package com.coderhouse.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.coderhouse.dto.ComprobanteRequest;
import com.coderhouse.dto.ComprobanteResponse;
import com.coderhouse.responses.ErrorResponse;
import com.coderhouse.services.ComprobanteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;


@RestController
@RequestMapping("/api/comprobantes")
public class ComprobanteController {

    @Autowired
    private ComprobanteService svc;

    
    @Operation(summary = "Crear un comprobante", description = "Crea un comprobante con validaciones de cliente, producto y stock.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Comprobante creado con éxito"),
        @ApiResponse(responseCode = "400", description = "Validaciones falladas"),
        @ApiResponse(responseCode = "404", description = "Cliente o producto no encontrado")
    })
    @PostMapping("/create")
    public ResponseEntity<?> crearComprobante(@RequestBody ComprobanteRequest request) {
        try {
            ComprobanteResponse resp = svc.crearComprobante(request);
            if (resp.getErrores() != null && !resp.getErrores().isEmpty()) {
                ErrorResponse error = new ErrorResponse("Validaciones fallaron", String.join("; ", resp.getErrores()));
                return ResponseEntity.badRequest().body(error);
            }
            return ResponseEntity.status(201).body(resp);
        } catch (IllegalArgumentException e) {
            ErrorResponse error = new ErrorResponse("Error", e.getMessage());
            return ResponseEntity.status(404).body(error);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}