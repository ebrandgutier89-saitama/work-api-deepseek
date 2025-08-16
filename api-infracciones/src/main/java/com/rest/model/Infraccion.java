package com.rest.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Infraccion {

	private String folio;
    private String numero_control;
    private boolean ban_pagada;
    private String fecha_infraccion;
    private String marca;
    private String subMarca;
    private String tipo;
    private String color;
    private String year;
    private String identificador;
    private String num_identificador;
    private String expedido;
    private String tipo_documento;
    private String calle;
    private String entre_calle;
    private String y_calle;
    private String colonia;
    private boolean remitido_deposito;
    private String doc_retenido;
    private Infractor infractor;
    private List<Liquidacion> liquidacion;
}
