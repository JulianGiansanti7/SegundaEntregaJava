package com.coderhouse.dto;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Schema(description = "DTO de Compra de im cliente", requiredProperties = {"clienteId","productoIds"})
public class CompraClienteDTO {
	
	@Schema(description = "ID del Cliente", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
	private Long clienteId;
	@Schema(description = "IDs de los productos", example = "[5,1,3]", requiredMode = Schema.RequiredMode.REQUIRED)
	private List<Long> productosIds;
}
