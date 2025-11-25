package com.company.ciudadela.api.dto;

import java.util.List;
public class LoginResponse {
    private final String accessToken;
    private final long expiresInSeconds;
    private final String username;
    private final List<String> roles;

    public LoginResponse(String accessToken, long expiresInSeconds, String username, List<String> roles) {
        this.accessToken = accessToken;
        this.expiresInSeconds = expiresInSeconds;
        this.username = username;
        this.roles = roles;
    }

    public String getAccessToken() { return accessToken; }
    public long getExpiresInSeconds() { return expiresInSeconds; }
    public String getUsername() { return username; }
    public List<String> getRoles() { return roles; }
}
