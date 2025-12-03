package com.coderhouse.dto;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(
    description = "Respuesta generada al crear un comprobante"
)
public class ComprobanteResponse {

    @Schema(
        description = "ID del comprobante generado",
        example = "12"
    )
    private Long comprobanteId;

    @Schema(
        description = "Fecha obtenida desde el servicio externo WorldClock o generada localmente",
        example = "2025-12-03T18:16Z"
    )
    private String fecha;

    @Schema(
        description = "Cantidad total de productos vendidos",
        example = "3"
    )
    private Integer cantidadTotal;

    @Schema(
        description = "Precio total de la venta",
        example = "2750.00"
    )
    private Double precioTotal;

    @Schema(
        description = "Lista de errores si hubo validaciones falladas; null si todo está OK",
        example = "[\"Stock insuficiente para producto 5\"]"
    )
    private List<String> errores;
}