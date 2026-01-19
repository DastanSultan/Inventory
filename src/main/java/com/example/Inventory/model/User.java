package com.example.Inventory.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
public class User {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @OneToMany(mappedBy = "user")
    private List<Ticket> tickets = new ArrayList<>();

    @OneToMany(mappedBy = "user")
    private List<Comment> comments = new ArrayList<>();

    @ManyToMany(mappedBy = "users")
    private List<Role> roles = new ArrayList<>();

    protected User(){}
    public User(String name, String email, String password){
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Business logic
    public void addTicket(Ticket ticket){
        if (!tickets.contains(ticket)){
            tickets.add(ticket);
            if (ticket.getUser() != this){
                ticket.setUser(this);
            }
        }
    }

    public void addComment(Comment comment){
        if (!comments.contains(comment)){
            comments.add(comment);
            if (comment.getUser() != this){
                comment.setUser(this);
            }
        }
    }
    public void addRole(Role role){
        if (!roles.contains(role)){
            roles.add(role);
            if (!role.getUsers().contains(this)){
                role.addUser(this);
            }
        }
    }


    // Getters
    public Long getId( ){
        return id;
    }

    public String getName( ){
        return name;
    }

    public String getEmail( ){
        return email;
    }

    public String getPassword( ){
        return password;
    }

    public List<Ticket> getTickets( ){
        return tickets;
    }

    public List<Comment> getComments( ){
        return comments;
    }

    public List<Role> getRoles( ){
        return roles;
    }
}
