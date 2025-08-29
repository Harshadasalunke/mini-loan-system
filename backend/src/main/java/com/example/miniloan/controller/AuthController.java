package com.example.miniloan.controller;

import com.example.miniloan.model.User;
import com.example.miniloan.repository.UserRepository;
import com.example.miniloan.service.UserService;
import com.example.miniloan.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@CrossOrigin(origins = "http://localhost:3000") // allow React frontend
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user){
        if(userRepository.findByUsername(user.getUsername()).isPresent()){
            return ResponseEntity.badRequest().body("USERNAME_TAKEN");
        }
        User saved = userService.register(user);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User req){
        if(req.getUsername() == null || req.getPassword() == null){
            return ResponseEntity.badRequest().body("Username or password missing");
        }

        Optional<User> u = userRepository.findByUsername(req.getUsername());
        if(!u.isPresent()) return ResponseEntity.status(401).body("INVALID_CREDENTIALS");

        User found = u.get();
        if(BCrypt.checkpw(req.getPassword(), found.getPassword())){
            String token = jwtUtil.generateToken(found.getUsername(), found.getId());
            return ResponseEntity.ok(token);
        } else return ResponseEntity.status(401).body("INVALID_CREDENTIALS");
    }
}
