package com.deepseek.api.api_deepseek.model;

public class OpenAIRequest {
	private String model;
    private Message[] messages;

}

public static class Message {
    private String role;
    private Content[] content;
}

public static class Content {
    private String type;
    private String text;
    private ImageUrl imageUrl;
}

public static class ImageUrl {
    private String url;