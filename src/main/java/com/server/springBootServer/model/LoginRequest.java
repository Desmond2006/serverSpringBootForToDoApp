package com.server.springBootServer.model;



public class LoginRequest {
    private String username;
    private String password;

    // Конструктор по умолчанию (нужен для Jackson)
    public LoginRequest() {
    }

    // Конструктор с параметрами
    public LoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Геттеры и сеттеры
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "LoginRequest{" +
                "username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}