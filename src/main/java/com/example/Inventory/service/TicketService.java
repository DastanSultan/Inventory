package com.example.Inventory.service;

import com.example.Inventory.dto.request.CreateTicketDto;
import com.example.Inventory.dto.response.TicketDto;
import com.example.Inventory.exception.consum.ResourseNotFoundException;
import com.example.Inventory.mapper.TicketMapper;
import com.example.Inventory.model.Comment;
import com.example.Inventory.model.Status;
import com.example.Inventory.model.Ticket;
import com.example.Inventory.model.User;
import com.example.Inventory.repository.CommentRepository;
import com.example.Inventory.repository.StatusRepository;
import com.example.Inventory.repository.TicketRepository;
import com.example.Inventory.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class TicketService{
    private final TicketRepository ticketRepository;
    private final StatusRepository statusRepository;
    private final UserRepository userRepository;
    private final CommentRepository commentRepository;

    public TicketService(TicketRepository ticketRepository, StatusRepository statusRepository, UserRepository userRepository, CommentRepository commentRepository){
        this.ticketRepository = ticketRepository;
        this.statusRepository = statusRepository;
        this.userRepository = userRepository;
        this.commentRepository = commentRepository;
    }

    // create Ticket
    public void createTicket(CreateTicketDto createTicketDto){
        Ticket ticket = new Ticket(createTicketDto.getTitle(), createTicketDto.getMessage());
        Status statusName = statusRepository.findByName("IN PROGRESS")
                .orElseThrow(() -> new ResourseNotFoundException("Status not found"));
        ticket.setStatus(statusName);
        ticketRepository.save(ticket);
    }

    // add Ticket to User
    public void addTicketToComment(Long ticketId, Long commentId){
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResourseNotFoundException("Ticket not found"));
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourseNotFoundException("Comment not found"));
        ticket.addComment(comment);
    }

    public void addStatusToTicket(Long ticketId, Long statusId){
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResourseNotFoundException("Ticket not found"));
        Status status = statusRepository.findById(statusId)
                .orElseThrow(() -> new ResourseNotFoundException("Status not found"));
        ticket.setStatus(status);
    }

    // get all
    public List<TicketDto> getAll(){
        return ticketRepository.findAll().stream().map(TicketMapper::ticketDto).toList();
    }
}
