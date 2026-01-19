package com.example.Inventory.controller;

import com.example.Inventory.exception.consum.ResourseNotFoundException;
import com.example.Inventory.model.Comment;
import com.example.Inventory.model.Ticket;
import com.example.Inventory.model.User;
import com.example.Inventory.service.CommentService;
import com.example.Inventory.service.UserService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController{
    private final UserService userService;
    private final CommentService commentService;

    public UserController(UserService userService, CommentService commentService){
        this.userService = userService;
        this.commentService = commentService;
    }

    // add Ticket to User
    @PostMapping
    public void addTicketToUser(@PathVariable Long userId,@PathVariable Long ticketId){
        userService.addTicketToUser(userId, ticketId);
    }

//    // add Comment to User
//    @PostMapping
//    public void addComment(@PathVariable Long userId,@PathVariable Long commentId){
//        userService.addComment(userId, commentId);
//    }
}
