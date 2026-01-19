package com.example.Inventory.service;

import com.example.Inventory.dto.request.CreateCommentDto;
import com.example.Inventory.dto.response.CommentDto;
import com.example.Inventory.mapper.CommentMapper;
import com.example.Inventory.model.Comment;
import com.example.Inventory.repository.CommentRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class CommentService{
    private final CommentRepository commentRepository;

    public CommentService(CommentRepository commentRepository){
        this.commentRepository = commentRepository;
    }

    // create Comment
    public ResponseEntity<String> createComment(CreateCommentDto commentDto){
        Comment comment = new Comment(commentDto.getMessage());
        commentRepository.save(comment);
        return ResponseEntity.ok("Comment saved");
    }

    // get all
    public List<CommentDto> getAllComment(){
        return commentRepository.findAll().stream().map(CommentMapper::commentDto).toList();
    }
}
