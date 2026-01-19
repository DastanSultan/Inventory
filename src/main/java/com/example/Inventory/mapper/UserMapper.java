package com.example.Inventory.mapper;

import com.example.Inventory.dto.response.UserDto;
import com.example.Inventory.model.Ticket;
import com.example.Inventory.model.User;
import com.example.Inventory.repository.CommentRepository;

import java.util.List;

public class UserMapper{
    public static UserDto userDto(User user, CommentRepository commentRepository){
        List<String> ticketsTitle = user.getTickets()
                .stream()
                .map(Ticket ::getTitle)
                .toList();
        long commentCount = commentRepository.countCommentsByUserId(user.getId());
        return new UserDto(user.getName(), user.getEmail(), ticketsTitle, commentCount);
    }
}
