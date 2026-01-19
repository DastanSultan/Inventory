package com.example.Inventory.dto.request;

import jakarta.validation.constraints.NotBlank;

public class CreateCommentDto{
    @NotBlank(message = "Message can't be empty")
    private String message;
    protected CreateCommentDto() {}
    public CreateCommentDto(String message){
        this.message = message;
    }

    public String getMessage( ){
        return message;
    }
}
