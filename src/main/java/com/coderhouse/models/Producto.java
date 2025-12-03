package com.coderhouse.models;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "Productos")
@Schema(description = "Modelo de Producto del comercio")
public class Producto {

    @Schema(
        description = "ID del Producto",
        example = "5",
        accessMode = Schema.AccessMode.READ_ONLY
    )
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Schema(
        description = "Nombre del Producto",
        example = "iPhone 11 Pro",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @Column(name = "Nombre", nullable = false)
    private String nombre;

    @Schema(
        description = "Precio actual del Producto",
        example = "1500",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @Column(name = "Precio", nullable = false, unique = true)
    private int precio;

    @Schema(
        description = "Stock disponible del Producto",
        example = "30",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @Column(name = "Stock", nullable = false, unique = true)
    private int stock;

    @Schema(
        description = "Lista de clientes que compraron este producto (no visible en JSON)",
        accessMode = Schema.AccessMode.READ_ONLY
    )
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "producto_vendido",
            joinColumns = @JoinColumn(name = "producto_id"),
            inverseJoinColumns = @JoinColumn(name = "cliente_id")
    )
    @JsonIgnore
    private List<Cliente> clientes = new ArrayList<>();

    @Schema(
        description = "Categoría asociada al producto",
        example = "{\"id\": 3, \"nombre\": \"Celulares\"}"
    )
    @ManyToOne(fetch = FetchType.EAGER)
    private Categoria categoria;
}
