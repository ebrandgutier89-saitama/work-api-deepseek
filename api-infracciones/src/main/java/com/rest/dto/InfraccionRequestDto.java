package com.rest.dto;

import java.util.List;

import com.rest.model.Infraccion;

import lombok.Data;

@Data
public class InfraccionRequestDto {
	
	 private List<Infraccion> infracciones;

}
