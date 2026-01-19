package com.example.Inventory.dto.response;

import java.util.ArrayList;
import java.util.List;

public class UserDto {
    private String name;
    private String email;
    private List<String> ticketsTitle = new ArrayList<>();
    private Long commentsCount;
    public UserDto(String name, String email, List<String> ticketsTitle, Long commentsCount){
        this.name = name;
        this.email = email;
        this.ticketsTitle = ticketsTitle;
        this.commentsCount = commentsCount;
    }

    // Getters
    public String getName( ){
        return name;
    }

    public String getEmail( ){
        return email;
    }

    public List<String> getTicketsTitle( ){
        return ticketsTitle;
    }

    public Long getCommentsCount( ){
        return commentsCount;
    }
}
