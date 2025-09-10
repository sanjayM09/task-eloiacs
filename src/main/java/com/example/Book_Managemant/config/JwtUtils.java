package com.example.Book_Managemant.config;


import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.Book_Managemant.entity.User;
import com.example.Book_Managemant.repo.UserRepository;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

@Component
public class JwtUtils {

    private static final String SECRET = "G3!6f78hYkPqzL#CvW!nR5m2jT9bQxV0s1JwEfU8dKc@LZpNx7BdAhXgMeYsRtKo";
    private static final SecretKey secretKey = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

    private final int jwtExpirationMs = 86400000; // 1 day

    
//    private final int jwtExpirationMs = 604800000; // 1 year

    @Autowired
    private UserRepository repo;

//    @Autowired
//    private RoleRepository roleRepository;

    public String generateToken(String username) {
        User user = repo.findByEmail(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String roleName = user.getRoles(); // ✅ Get directly from User table

        return Jwts.builder()
                .setSubject(username)
                .claim("role", roleName) // Example: "ADMIN"
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
                .signWith(secretKey, SignatureAlgorithm.HS512)
                .compact();
    }


    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public Set<String> extractRoles(String token) {
        String rolesString = Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .get("role", String.class);

        return new HashSet<>(Arrays.asList(rolesString.split(",")));
    }

    public boolean isTokenValid(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}
