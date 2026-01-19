package com.example.Inventory.service;

import com.example.Inventory.exception.consum.ResourseNotFoundException;
import com.example.Inventory.model.Comment;
import com.example.Inventory.model.Ticket;
import com.example.Inventory.model.User;
import com.example.Inventory.repository.CommentRepository;
import com.example.Inventory.repository.TicketRepository;
import com.example.Inventory.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class UserService{
    private final UserRepository userRepository;
    private final TicketRepository ticketRepository;
    private final CommentRepository commentRepository;

    public UserService(UserRepository userRepository, TicketRepository ticketRepository, CommentRepository commentRepository){
        this.userRepository = userRepository;
        this.ticketRepository = ticketRepository;
        this.commentRepository = commentRepository;
    }

    // add Ticket to User
    public void addTicketToUser(Long userId, Long ticketId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourseNotFoundException("User not found"));
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResourseNotFoundException("Ticket not found"));
        user.addTicket(ticket);
    }

    // add Comment to User
    public void addComment(Long userId, Long commentId){
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourseNotFoundException("User not found"));
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourseNotFoundException("Comment not found"));
        user.addComment(comment);
    }
}
