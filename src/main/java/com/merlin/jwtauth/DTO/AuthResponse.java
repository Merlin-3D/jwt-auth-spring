package com.merlin.jwtauth.DTO;

public class AuthResponse {

    private String token;
    private String username;
    private Long expiresAt;

    public AuthResponse(String token, String username, Long expiresAt) {
        this.token = token;
        this.username = username;
        this.expiresAt = expiresAt;
    }

    public String getToken() {
        return token;
    }

    public String getUsername() {
        return username;
    }

    public Long getExpiresAt() {
        return expiresAt;
    }
}
