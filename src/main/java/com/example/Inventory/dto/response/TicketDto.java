package com.example.Inventory.dto.response;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TicketDto{
    private String title;
    private String message;
    private String status;
    private LocalDate localDate;
    private String userName;
    private List<CommentDto> commentList = new ArrayList<>();
    public TicketDto(String title, String message, String status, LocalDate localDate, String userName, List<CommentDto> commentDtos){
        this.title = title;
        this.message = message;
        this.status = status;
        this.localDate = localDate;
        this.userName = userName;
        this.commentList = commentDtos;
    }
    // Getters
    public String getTitle( ){
        return title;
    }
    public String getMessage( ){
        return message;
    }

    public String getStatus( ){
        return status;
    }

    public LocalDate getLocalDate( ){
        return localDate;
    }

    public String getUserName( ){
        return userName;
    }

    public List<CommentDto> getCommentList( ){
        return commentList;
    }
}
