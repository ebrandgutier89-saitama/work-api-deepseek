package com.rest.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rest.dto.RefreshTokenRequestDto;
import com.rest.dto.RefreshTokenResponseDto;
import com.rest.dto.TokenRequestDto;
import com.rest.dto.TokenResponseDto;
import com.rest.service.TokenService;

@RestController
@RequestMapping("/api")
public class TokenController {
	
	@Autowired
	private TokenService tokenService;
	
	@PostMapping("/auth/login-api")
	public ResponseEntity<TokenResponseDto>postToken(@RequestBody TokenRequestDto request){
		System.out.println("consultando token...");
		TokenResponseDto response = tokenService.consultarToken(request);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	@PostMapping("/auth/refresh")
	public ResponseEntity<RefreshTokenResponseDto>postRefreshToken(@RequestBody RefreshTokenRequestDto request){
		System.out.println("consultando refresh token...");
		RefreshTokenResponseDto response = tokenService.consultarRefreshToken(request);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

}
