package com.example.Inventory.dto.request;

import jakarta.validation.constraints.NotBlank;

public class RegisterRequest{
    @NotBlank(message = "Name can't be empty")
    private String name;

    @NotBlank(message = "Email can't be empty")
    private String email;

    @NotBlank(message = "Password can't be empty")
    private String password;

    private String role;

    public RegisterRequest(String name, String email, String password, String role){
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // Getters

    public String getName( ){
        return name;
    }

    public String getEmail( ){
        return email;
    }

    public String getPassword( ){
        return password;
    }

    public String getRole( ){
        return role;
    }
}
