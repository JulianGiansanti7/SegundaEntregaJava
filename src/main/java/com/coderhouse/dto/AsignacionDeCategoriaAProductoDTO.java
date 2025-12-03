package com.coderhouse.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "DTO de Asignacion de Categoria a un Producto", requiredProperties = {"productoId","categoriaId"})
public class AsignacionDeCategoriaAProductoDTO {

	@Schema(description = "ID del Producto", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
	private Long productoId;
	@Schema(description = "ID del Categoria", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
	private Long categoriaId;
}
