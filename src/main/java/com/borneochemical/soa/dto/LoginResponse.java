package com.borneochemical.soa.dto;

public class LoginResponse {
    private String status;   // e.g., "success" or "error"
    private String message;

    public LoginResponse() {}
    public LoginResponse(String status, String message) {
        this.status = status;
        this.message = message;
    }

    // Getters and setters
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
}