package com.rest.dto;

import lombok.Data;

@Data
public class InfraccionPagoResponseDto {

	private String info;
	private String[] errors;
}
