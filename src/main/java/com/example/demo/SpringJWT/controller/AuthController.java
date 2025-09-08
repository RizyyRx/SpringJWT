package com.example.demo.SpringJWT.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.SpringJWT.entity.User;
import com.example.demo.SpringJWT.jwt.JwtUtils;
import com.example.demo.SpringJWT.repository.UserRepository;

// Register and Login endpoints
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private UserRepository userRepo;
 
    @Autowired
    private PasswordEncoder encoder;
 
    @Autowired
    private JwtUtils jwtUtils;
 
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        userRepo.save(user);
        return ResponseEntity.ok("User registered");
    }
 
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        User dbUser = userRepo.findByUsername(user.getUsername()).orElseThrow();
        if (encoder.matches(user.getPassword(), dbUser.getPassword())) {
            String token = jwtUtils.generateJwtToken(new org.springframework.security.core.userdetails.User(
                dbUser.getUsername(), dbUser.getPassword()));
            return ResponseEntity.ok(token);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
    }
}
