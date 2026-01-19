package com.example.Inventory.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "comments")
public class Comment{

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String message;

    private LocalDate localDate;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "ticket_id")
    private Ticket ticket;

    protected Comment(){}
    public Comment(String message){
        this.message = message;
    }
    @PrePersist
    public void onCreate(){
        this.localDate = LocalDate.now();
    }

    // Business logic
    public void setUser(User user){
        this.user = user;
    }

    public void setTicket(Ticket ticket){
        this.ticket = ticket;
    }

    // Getters
    public Long getId( ){
        return id;
    }

    public String getMessage( ){
        return message;
    }

    public LocalDate getLocalDate( ){
        return localDate;
    }

    public User getUser( ){
        return user;
    }

    public Ticket getTicket( ){
        return ticket;
    }
}
