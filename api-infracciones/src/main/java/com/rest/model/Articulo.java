package com.rest.model;

import java.math.BigDecimal;
import lombok.Data;


@Data
public class Articulo {
	 	private int id;
	    private BigDecimal importe;
	    private BigDecimal descuento;
	    private BigDecimal total;
}
