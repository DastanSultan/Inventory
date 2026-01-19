package com.example.Inventory.controller;

import com.example.Inventory.dto.request.CreateCommentDto;
import com.example.Inventory.dto.response.CommentDto;
import com.example.Inventory.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comment")
public class CommentController{
    private final CommentService commentService;

    public CommentController(CommentService commentService){
        this.commentService = commentService;
    }

    // create Comment
    @PostMapping
    public void createComment(@Valid @RequestBody CreateCommentDto commentDto){
        commentService.createComment(commentDto);
    }

    // get all
    @GetMapping
    public List<CommentDto> getAllComment(){
        return commentService.getAllComment();
    }

}
