package com.example.Inventory.config;

import com.example.Inventory.model.Role;
import com.example.Inventory.model.Status;
import com.example.Inventory.repository.RoleRepository;
import com.example.Inventory.repository.StatusRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitalizer{
    private final RoleRepository roleRepository;
    private final StatusRepository statusRepository;

    public DataInitalizer(RoleRepository roleRepository, StatusRepository statusRepository){
        this.roleRepository = roleRepository;
        this.statusRepository = statusRepository;
    }

    @PostConstruct
    public void status(){
        List<String> statuts = List.of("OPEN", "IN PROGRESS", "COMPLETED");
        for (String s : statuts){
            if (!statusRepository.existsByName(s)){
                statusRepository.save(new Status(s));
                System.out.println("Status added");
            }
        }
    }

    @PostConstruct
    public void roles(){
        List<String> roles = List.of("ROLE_USER", "ROLE_ADMIN");
        for (String role : roles ){
            if (!roleRepository.existsByName(role)){
                roleRepository.save(new Role(role));
                System.out.println("Role addes");
            }
        }
    }
}
