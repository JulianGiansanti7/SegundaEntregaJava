package com.coderhouse.models;

import java.util.ArrayList;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "Clientes")
@Schema(description = "Modelo de Cliente del comercio")
public class Cliente {

    @Schema(
        description = "ID del Cliente",
        example = "1",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Schema(
        description = "Nombre del Cliente",
        example = "Julian",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @Column(name = "Nombre", nullable = false)
    private String nombre;

    @Schema(
        description = "Apellido del Cliente",
        example = "Giansanti",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @Column(name = "Apellido", nullable = false)
    private String apellido;

    @Schema(
        description = "Email del Cliente",
        example = "julian@example.com",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @Column(name = "Email", nullable = false)
    private String email;

    @Schema(
        description = "Teléfono del Cliente",
        example = "3415551122"
    )
    @Column(name = "Telefono")
    private int tel;

    @Schema(
        description = "Lista de productos adquiridos por el Cliente",
        accessMode = Schema.AccessMode.READ_ONLY
    )
    @ManyToMany(mappedBy = "clientes", fetch = FetchType.EAGER)
    private List<Producto> productos = new ArrayList<>();
}
