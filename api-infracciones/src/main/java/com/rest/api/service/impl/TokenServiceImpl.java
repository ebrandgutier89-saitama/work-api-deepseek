package com.rest.api.service.impl;

import java.io.IOException;

import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.rest.dto.RefreshTokenRequestDto;
import com.rest.dto.RefreshTokenResponseDto;
import com.rest.dto.TokenRequestDto;
import com.rest.dto.TokenResponseDto;
import com.rest.service.TokenService;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

@Service
public class TokenServiceImpl implements TokenService {
	
	private static final OkHttpClient client = new OkHttpClient();
	private static final Gson gson = new Gson();

	@Override
	public TokenResponseDto consultarToken(TokenRequestDto requestToken) {
		
		MediaType JSON = MediaType.parse("application/json; charset=utf-8");
		
		//Url 
		String url = "http://localhost:8080/auth/login-api";
		
		TokenResponseDto tokenResponse = new TokenResponseDto();

		RequestBody body = RequestBody.create(requestToken.toString(), JSON);
        Request request = new Request.Builder()
                .url(url)
                .post(body)
                .build();
		
        try (Response response = client.newCall(request).execute()) {
            if (response.isSuccessful()) {
                ResponseBody responseBody = response.body();
                if (responseBody != null) {
                    String json = responseBody.string();
                     tokenResponse = gson.fromJson(json, TokenResponseDto.class); // Mapeo a TokenResponseDto

                    if (tokenResponse != null) {
                        System.out.println("Access Token: " + tokenResponse.getAccess());
                    } else {
                        System.out.println("Failed to parse TokenResponseDto");
                    }
                }
            } else {
                System.out.println("GET Error: " + response.code());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
		return tokenResponse;
	}

	@Override
	public RefreshTokenResponseDto consultarRefreshToken(RefreshTokenRequestDto requestRefreshToken) {
MediaType JSON = MediaType.parse("application/json; charset=utf-8");
		
		//Url 
		String url = "http://localhost:8080/auth/refresh";
		
		RefreshTokenResponseDto tokenResponse = new RefreshTokenResponseDto();

		RequestBody body = RequestBody.create(requestRefreshToken.toString(), JSON);
        Request request = new Request.Builder()
                .url(url)
                .post(body)
                .build();
		
        try (Response response = client.newCall(request).execute()) {
            if (response.isSuccessful()) {
                ResponseBody responseBody = response.body();
                if (responseBody != null) {
                    String json = responseBody.string();
                     tokenResponse = gson.fromJson(json, RefreshTokenResponseDto.class); // Mapeo a TokenResponseDto

                    if (tokenResponse != null) {
                        System.out.println("Access Token: " + tokenResponse.getAccess());
                    } else {
                        System.out.println("Failed to parse TokenResponseDto");
                    }
                }
            } else {
                System.out.println("GET Error: " + response.code());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
		return tokenResponse;
	}
}
