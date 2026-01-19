package com.example.Inventory.service;

import com.example.Inventory.dto.request.LoginRequest;
import com.example.Inventory.dto.request.RegisterRequest;
import com.example.Inventory.exception.consum.ResourseNotFoundException;
import com.example.Inventory.model.Role;
import com.example.Inventory.model.User;
import com.example.Inventory.repository.RoleRepository;
import com.example.Inventory.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class AuthService{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;
    private final JWTService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, RoleRepository roleRepository, JWTService jwtService){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
        this.jwtService = jwtService;
    }

    // register
    public void register(RegisterRequest request){
        if (userRepository.existsByEmail(request.getEmail())){
            throw new ResourseNotFoundException("Email already exist");
        }
        User user = new User(request.getName(), request.getEmail(), passwordEncoder.encode(request.getPassword()));
        String roleName = request.getRole() != null ? request.getRole() : "ROLE_USER";
        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new UsernameNotFoundException("Role not found"));
        user.addRole(role);
        userRepository.save(user);
    }

    public String login(LoginRequest loginRequest){
        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())){
            throw new RuntimeException("Wrong password");
        }
        return jwtService.generateToken(user.getEmail());
    }
}
