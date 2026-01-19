package com.example.Inventory.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

public class JWTService{
    private final String SECRET_KEY = "dfsgerknfwe=efwfr-gvergerkng213456kjndvergoenbgo4835u3482jenrfksdv";
    private final long EXPIRATION = 1000 * 60 * 60;

    public Key getKeys(){
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
    }
    public String generateToken(String email){
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(getKeys())
                .compact();
    }

    public String exactEmail(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getKeys())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}