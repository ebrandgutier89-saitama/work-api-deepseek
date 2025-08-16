package com.rest.model;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class PagoInfraccion {

	private String metodo_pago;
    private BigDecimal subtotal;
    private BigDecimal descuento;
    private BigDecimal recargos;
    private BigDecimal total;
}
