package com.example.umlanalyzer.model;

import java.time.LocalDateTime;
import java.time.LocalDateTime;

public class ChatMessage {
    private String username;
    private String message;
    private String response;
    private LocalDateTime timestamp;

    // Конструкторы, геттеры и сеттеры
    public ChatMessage() {
        this.timestamp = LocalDateTime.now();
    }

    public ChatMessage(String username, String message) {
        this();
        this.username = username;
        this.message = message;
    }

    // Геттеры и сеттеры...
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getResponse() { return response; }
    public void setResponse(String response) { this.response = response; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
