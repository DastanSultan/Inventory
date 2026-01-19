package com.example.Inventory.dto.response;

import java.time.LocalDate;

public class CommentDto{

    private String message;
    private LocalDate localDate;
    private String userName;
    private String ticketTitle;

    public CommentDto(String message, LocalDate localDate, String userName, String ticketTitle){
        this.message = message;
        this.localDate = localDate;
        this.userName = userName;
        this.ticketTitle = ticketTitle;
    }

    // Getters
    public String getMessage( ){
        return message;
    }

    public LocalDate getLocalDate( ){
        return localDate;
    }

    public String getUserName( ){
        return userName;
    }

    public String getTicketTitle( ){
        return ticketTitle;
    }
}
