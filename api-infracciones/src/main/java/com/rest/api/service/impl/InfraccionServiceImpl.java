package com.rest.api.service.impl;


import java.io.IOException;

import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.rest.dto.InfraccionPagoRequestDto;
import com.rest.dto.InfraccionPagoResponseDto;
import com.rest.service.InfraccionService;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;




@Service
public class InfraccionServiceImpl implements InfraccionService {

	private static final OkHttpClient client = new OkHttpClient();
	private static final Gson gson = new Gson();
	
	@Override
	public InfraccionPagoResponseDto updatePagoInfraccion(InfraccionPagoRequestDto infraccionPago) {
MediaType JSON = MediaType.parse("application/json; charset=utf-8");
		
		//Url 
		String url = "https://amecameca.serviciosqs.com/api/infringement/update-payment";
		
		InfraccionPagoResponseDto infraccionPagoResponse = new InfraccionPagoResponseDto();

		RequestBody body = RequestBody.create(infraccionPago.toString(), JSON);
        Request request = new Request.Builder()
                .url(url)
                .post(body)
                .head()
                .build();
		
        try (Response response = client.newCall(request).execute()) {
            if (response.isSuccessful()) {
                ResponseBody responseBody = response.body();
                if (responseBody != null) {
                    String json = responseBody.string();
                    infraccionPagoResponse = gson.fromJson(json, InfraccionPagoResponseDto.class); // Mapeo a InfraccionResponseDto

                    if (infraccionPagoResponse != null) {
                        System.out.println("infraccion response: " + infraccionPagoResponse.getInfo());
                    } else {
                        System.out.println("Failed to parse InfraccionResponseDto");
                    }
                }
            } else {
                System.out.println("GET Error: " + response.code());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
		return infraccionPagoResponse;
	}
	
	
	
	
	
	
	
	

}
