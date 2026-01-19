package com.example.Inventory.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tickets")
public class Ticket{

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String message;

    @Column(nullable = false)
    private LocalDate localDate;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "ticket")
    private List<Comment> comments = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "statusId")
    private Status status;

    protected Ticket(){}
    public Ticket(String title ,String message){
        this.message = message;
        this.title = title;
    }
    @PrePersist
    public void onCreate(){
        this.localDate = LocalDate.now();
    }

    // Business logic
    public void setUser(User user){
        this.user = user;
    }

    public void addComment(Comment comment){
        if (!comments.contains(comment)){
            comments.add(comment);
            if (comment.getTicket() != this){
                comment.setTicket(this);
            }
        }
    }

    public void setStatus(Status status){
        this.status = status;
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

    public String getTitle( ){
        return title;
    }

    public User getUser( ){
        return user;
    }

    public List<Comment> getComments( ){
        return comments;
    }

    public Status getStatus( ){
        return status;
    }
}
