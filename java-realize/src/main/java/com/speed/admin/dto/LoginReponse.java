package com.speed.admin.dto;

public class LoginReponse {
    private String message;
    private String password;

    public LoginReponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return this.message;
    }

    public String getPassword() {
        return this.password;
    }
}
