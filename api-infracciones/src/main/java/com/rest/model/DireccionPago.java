package com.rest.model;

import lombok.Data;

@Data
public class DireccionPago {

	private String ciudad;
    private String colonia;
    private String cp;
    private String num_exterior;
    private String num_interior;
    private String calle;
}
