package com.example.Inventory.controller;

import com.example.Inventory.dto.request.CreateTicketDto;
import com.example.Inventory.dto.response.TicketDto;
import com.example.Inventory.exception.consum.ResourseNotFoundException;
import com.example.Inventory.model.Comment;
import com.example.Inventory.model.Status;
import com.example.Inventory.model.Ticket;
import com.example.Inventory.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ticket")
public class TicketController{
    private final TicketService ticketService;

    public TicketController(TicketService ticketService){
        this.ticketService = ticketService;
    }

    // create Ticket
    @PostMapping
    public void createTicket(@Valid @RequestBody CreateTicketDto createTicketDto){
        ticketService.createTicket(createTicketDto);
    }



    @PostMapping("/{ticketId}/{statusId}")
    public void addStatusToTicket(@PathVariable Long ticketId, @PathVariable Long statusId){
        ticketService.addStatusToTicket(ticketId, statusId);
    }

    // get all
    @GetMapping
    public List<TicketDto> getAll(){
        return ticketService.getAll();
    }
}
