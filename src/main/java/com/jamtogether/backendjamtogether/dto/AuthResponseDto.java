package com.jamtogether.backendjamtogether.dto;

public class AuthResponseDto {

    private String token;

    // --- Constructor ---
    public AuthResponseDto(String token) {
        this.token = token;
    }

    // --- Getter y Setter ---
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}