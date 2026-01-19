package com.example.Inventory.mapper;

import com.example.Inventory.dto.response.CommentDto;
import com.example.Inventory.dto.response.TicketDto;
import com.example.Inventory.model.Ticket;

import java.util.List;

public class TicketMapper{
    public static TicketDto ticketDto(Ticket ticket){
        List<CommentDto> comments = ticket.getComments()
                .stream()
                .map(e -> new CommentDto(e.getMessage(), e.getLocalDate(), e.getUser().getName(),e.getTicket().getTitle())).toList();
        return new TicketDto(ticket.getTitle(), ticket.getMessage(),ticket.getStatus().getName(),ticket.getLocalDate(),ticket.getUser().getName(),comments);
    }
}
