package com.rest.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class DireccionInfractor {
	
	private String calle_p;
	private String ext;
	@JsonProperty("int")
	private String n_int;
	private String colonia_p;
	private String delegacion_municipio;
	private String entidad;

}
