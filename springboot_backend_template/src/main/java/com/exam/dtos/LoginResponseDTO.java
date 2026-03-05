package com.exam.dtos;

public class LoginResponseDTO {

    private String token;
    private String role;

    // ✅ REQUIRED: no-args constructor
    public LoginResponseDTO() {
    }

    // ✅ Optional convenience constructor
    public LoginResponseDTO(String token, String role) {
        this.token = token;
        this.role = role;
    }

    // ✅ REQUIRED getters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
