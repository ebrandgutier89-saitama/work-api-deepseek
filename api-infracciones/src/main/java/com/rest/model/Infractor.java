package com.rest.model;


import lombok.Data;


@Data
public class Infractor {

	private String nombre;
    private String paterno;
    private String materno;
    private String num_licencia;
    private String tipo_licencia;
    private String entidad_licencia;
    private DireccionInfractor direccion;
}
