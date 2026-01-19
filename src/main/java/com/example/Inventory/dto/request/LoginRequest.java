package com.example.Inventory.dto.request;

import jakarta.validation.constraints.NotBlank;

public class LoginRequest{
    @NotBlank (message = "Email can't be empty")
    private String email;

    @NotBlank(message = "Password can't be empty")
    private String password;

    protected LoginRequest(){}
    public LoginRequest(String email, String password){
        this.email = email;
        this.password = password;
    }

    // Getters
    public String getEmail( ){
        return email;
    }

    public String getPassword( ){
        return password;
    }
}
