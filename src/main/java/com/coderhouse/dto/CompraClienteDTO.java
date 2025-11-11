package com.coderhouse.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CompraClienteDTO {

	private Long clienteId;
	private List<Long> productosIds;
}
