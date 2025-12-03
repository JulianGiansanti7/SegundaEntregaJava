package com.coderhouse.models;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import lombok.Data;

@Data
@Entity
@Table(name = "LineasComprobante")
public class LineaComprobante {
	@Schema(
	        description = "ID único de la línea del comprobante",
	        example = "101",
	        accessMode = Schema.AccessMode.READ_ONLY
	    )
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Schema(
	        description = "Cantidad de unidades vendidas del producto",
	        example = "2",
	        requiredMode = Schema.RequiredMode.REQUIRED
	    )
	    @Column(nullable = false)
	    private Integer cantidad;

	    @Schema(
	        description = "Precio unitario del producto al momento de la venta",
	        example = "1500.00",
	        requiredMode = Schema.RequiredMode.REQUIRED
	    )
	    @Column(nullable = false)
	    private Double precioUnitario;

	    @Schema(
	        description = "Producto vendido en esta línea",
	        requiredMode = Schema.RequiredMode.REQUIRED
	    )
	    @ManyToOne(fetch = FetchType.EAGER)
	    private Producto producto;

	    @Schema(
	        description = "Comprobante al cual pertenece esta línea. No se envía ni se edita desde las solicitudes.",
	        accessMode = Schema.AccessMode.READ_ONLY
	    )
	    @ManyToOne(fetch = FetchType.LAZY)
	    private Comprobante comprobante;
}