package com.example.Inventory.security;

import com.example.Inventory.repository.UserRepository;
import com.example.Inventory.service.JWTService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class JwtAuthFilter extends OncePerRequestFilter{
    private final JWTService jwtService;
    private final UserRepository userRepository;

    public JwtAuthFilter(JWTService jwtService, UserRepository userRepository){
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException{
        var authHeader = request.getHeader("Authentication");
        if (authHeader == null || !authHeader.startsWith("Bearer ")){
            filterChain.doFilter(request, response);
            return;
        }

        var token = authHeader.substring(7);
        var email = jwtService.exactEmail(token);
        if (email != null && SecurityContextHolder.getContext().getAuthentication() == null){

        }
    }

    public
}













package com.example.Inventory.security;

import com.example.Inventory.repository.UserRepository;
import com.example.Inventory.service.JWTService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class JwtAuthFilter extends OncePerRequestFilter{

    private final JWTService jwtService;
    private final UserRepository userRepository;

    public JwtAuthFilter(JWTService jwtService, UserRepository userRepository){
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException{

        var authHeader = request.getHeader("Authentication");
        if (authHeader == null || !authHeader.startsWith("Barear ")){
            filterChain.doFilter(request, response);
            return;
        }

        var token = authHeader.substring(7);
        var email = jwtService.exactEmail(token);
        if (email != null && SecurityContextHolder.getContext().getAuthentication() == null){
            var user = userRepository.findByEmail(email).orElse(null);
            if (user != null){
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(user, null);
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);

            }
        }
        filterChain.doFilter(request, response);
    }
}
