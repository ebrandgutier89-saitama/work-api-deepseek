package com.rest.dto;

import lombok.Data;

@Data
public class TokenResponseDto {
	
	private String refresh;
	private String access;
}
