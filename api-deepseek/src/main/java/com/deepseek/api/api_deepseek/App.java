package com.deepseek.api.api_deepseek;


import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Base64;

import org.json.JSONArray;
import org.json.JSONObject;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/**
 * Hello world!
 *
 */
public class App {

	  public static final String DEEPSEEK_API_URL = "https://api.deepseek.com/chat/completions";
	    public static final String API_KEY_CLIENT = "sk-1ac13f72e1ee43668c8acc8b16c828e6";
	    static File imageFile = new File("/home/saitama/Descargas/Ticket.jpeg");
    public static void main(String[] args) throws IOException {
        System.out.println("Iniciando aplicación de analisis de imagenes para extraer texto");

        analizarImagen(imageFile);
        // Ruta de la imagen que deseas analizar
        

    }
    
    public static void analizarImagen(File image) throws IOException {

  
    
    	OkHttpClient client = new OkHttpClient();

        MediaType mediaType = MediaType.parse("application/json");

        JSONObject requestBody = new JSONObject();
        requestBody.put("model", "deepseek-chat"); // Asegúrate de usar el modelo correcto

        JSONArray messagesArray = new JSONArray();
        JSONObject userMessage = new JSONObject();
        userMessage.put("role", "user");

        JSONArray contentArray = new JSONArray();
        JSONObject textContent = new JSONObject();
        textContent.put("type", "text");
        textContent.put("text", "What's in this image?");
        contentArray.put(textContent);

        JSONObject imageUrlContent = new JSONObject();
        imageUrlContent.put("type", "image_url");
        JSONObject imageUrlObject = new JSONObject();

        // Convertir la imagen a Base64
        byte[] fileContent = Files.readAllBytes(imageFile.toPath());
        String encodedImage = Base64.getEncoder().encodeToString(fileContent);

        // Incluir la imagen Base64 en la URL
        imageUrlObject.put("url", "data:image/jpeg;base64," + encodedImage); // Ajusta el tipo MIME si es necesario
        imageUrlContent.put("image_url", imageUrlObject);
        contentArray.put(imageUrlContent);

        userMessage.put("content", contentArray);
        messagesArray.put(userMessage);

        requestBody.put("messages", messagesArray);

        RequestBody body = RequestBody.create(requestBody.toString(), mediaType);
        Request request = new Request.Builder()
                .url(DEEPSEEK_API_URL)
                .post(body)
                .addHeader("Authorization", "Bearer " + API_KEY_CLIENT)
                .addHeader("Content-Type", "application/json")
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Código de respuesta inesperado: " + response);
            }

            String responseBody = response.body().string();
            System.out.println(responseBody);

            // Analizar la respuesta JSON aquí si es necesario
        }
    }



    
}