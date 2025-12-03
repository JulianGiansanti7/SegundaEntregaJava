package com.coderhouse.models;

import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Schema(description = "Modelo de Venta realizada por un cliente, incluyendo productos y fecha")
public class Venta {

    @Schema(
        description = "ID único de la venta",
        example = "20",
        accessMode = Schema.AccessMode.READ_ONLY
    )
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Schema(
        description = "Cliente que realizó la venta",
        example = "{\"id\":1, \"nombre\":\"Julian\", \"apellido\":\"Giansanti\"}",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @ManyToOne
    private Cliente cliente;

    @Schema(
        description = "Listado de productos incluidos en la venta",
        example = "[{\"id\":5,\"nombre\":\"iPhone 11\",\"precio\":1500}]",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @ManyToMany
    private List<Producto> productos;

    @Schema(
        description = "Fecha y hora en que se realizó la venta",
        example = "2025-12-03T18:16:00",
        accessMode = Schema.AccessMode.READ_ONLY
    )
    private LocalDateTime fecha;
}