package com.example.umlanalyzer.model;

public class UserSession {
    private String username;
    private String userId;

    // Конструкторы, геттеры и сеттеры
    public UserSession() {}

    public UserSession(String username, String userId) {
        this.username = username;
        this.userId = userId;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
}