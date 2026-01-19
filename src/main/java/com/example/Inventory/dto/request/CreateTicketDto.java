package com.example.Inventory.dto.request;

import jakarta.validation.constraints.NotBlank;

public class CreateTicketDto{

    @NotBlank(message = "Title can't be empty")
    private String title;

    @NotBlank(message = "Message can't be empty")
    private String message;

    public CreateTicketDto(String title, String message){
        this.title = title;
        this.message = message;
    }

    public String getMessage( ){
        return message;
    }

    public String getTitle( ){
        return title;
    }
}
