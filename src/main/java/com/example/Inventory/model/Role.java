package com.example.Inventory.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Role {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @ManyToMany
    @JoinTable(name = "role_user",
    joinColumns = @JoinColumn(name = "roleId"),
    inverseJoinColumns = @JoinColumn(name = "userId"))
    private List<User> users = new ArrayList<>();

    protected Role(){}
    public Role(String name){
        this.name = name;
    }
    public void addUser(User user){
        if (!users.contains(user)){
            users.add(user);
            if (!user.getRoles().contains(this)){
                user.addRole(this);
            }
        }
    }


    public Long getId( ){
        return id;
    }

    public String getName( ){
        return name;
    }

    public List<User> getUsers( ){
        return users;
    }
}
