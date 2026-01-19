package com.example.Inventory.mapper;

import com.example.Inventory.dto.response.CommentDto;
import com.example.Inventory.model.Comment;

public class CommentMapper{

    public static CommentDto commentDto(Comment comment){
        return new CommentDto(comment.getMessage(), comment.getLocalDate(),comment.getUser().getName(),comment.getTicket().getTitle());
    }
}
