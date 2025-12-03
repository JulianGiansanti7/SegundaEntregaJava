package com.coderhouse.models;

import java.util.ArrayList;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "Comprobantes")
@Schema(description = "Modelo de Comprobante generado tras una venta")
public class Comprobante {

    @Schema(
        description = "ID único del comprobante",
        example = "10",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Schema(
        description = "Fecha de creación del comprobante. Puede provenir del servicio externo WorldClock o fallback local.",
        example = "2025-12-03T18:16Z",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @Column(name = "Fecha", nullable = false)
    private String fecha;

    @Schema(
        description = "Listado de líneas del comprobante, con los productos vendidos y sus cantidades",
        accessMode = Schema.AccessMode.READ_ONLY
    )
    @OneToMany(
        mappedBy = "comprobante",
        cascade = CascadeType.ALL,
        fetch = FetchType.EAGER,
        orphanRemoval = true
    )
    private List<LineaComprobante> lineas = new ArrayList<>();

    @Schema(
        description = "Total monetario de la venta",
        example = "2750.00",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @Column(name = "Total", nullable = false)
    private Double total;

    @Schema(
        description = "Cantidad total de productos vendidos (suma de todas las líneas)",
        example = "3",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @Column(name = "CantidadTotal", nullable = false)
    private Integer cantidadTotal;
}
