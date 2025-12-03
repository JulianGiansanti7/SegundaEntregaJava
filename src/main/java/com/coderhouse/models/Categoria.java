package com.coderhouse.models;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "Categorias")
@Schema(description = "Modelo de Categoria de productos")
public class Categoria {

    @Schema(
        description = "ID de la Categoria",
        requiredMode = Schema.RequiredMode.REQUIRED,
        example = "1"
    )
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Schema(
        description = "Nombre de la Categoria",
        requiredMode = Schema.RequiredMode.REQUIRED,
        example = "Celulares"
    )
    @Column(name = "Nombre", nullable = false)
    private String nombre;

    @Schema(
        description = "Listado de productos asociados a esta categoria (no se muestra en las respuestas JSON)",
        accessMode = Schema.AccessMode.READ_ONLY
    )
    @OneToMany(mappedBy = "categoria", fetch = FetchType.EAGER)
    @JsonIgnore
    private List<Producto> productos = new ArrayList<>();
}