package com.example.Inventory.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "status")
public class Status{
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @OneToMany(mappedBy = "status")
    private List<Ticket> tickets = new ArrayList<>();

    protected Status(){}
    public Status(String name){
        this.name = name;
    }

    // Business logic
    public void addTicket(Ticket ticket){
        if (!tickets.contains(ticket)){
            tickets.add(ticket);
            if (ticket.getStatus() != this){
                ticket.setStatus(this);
            }
        }
    }

    public Long getId( ){
        return id;
    }

    public String getName( ){
        return name;
    }

    public List<Ticket> getTickets( ){
        return tickets;
    }
}
