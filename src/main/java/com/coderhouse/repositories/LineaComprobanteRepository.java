package com.coderhouse.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.coderhouse.models.LineaComprobante;

public interface LineaComprobanteRepository extends JpaRepository<LineaComprobante, Long> {
	
}
