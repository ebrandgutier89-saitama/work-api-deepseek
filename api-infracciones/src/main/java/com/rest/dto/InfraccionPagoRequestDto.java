package com.rest.dto;

import com.rest.model.Contribuyente;
import com.rest.model.DireccionPago;
import com.rest.model.PagoInfraccion;

import lombok.Data;

@Data
public class InfraccionPagoRequestDto {
	private String folio;
	private Contribuyente contribuyente;
	private DireccionPago direccion;
	private PagoInfraccion pago;
}
