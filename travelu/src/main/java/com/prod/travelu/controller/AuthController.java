package com.prod.travelu.controller;

import com.prod.travelu.entity.User;
import com.prod.travelu.security.JwtUtil;
import com.prod.travelu.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    public AuthController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    // POST /api/auth/register
    // Body: { "name": "Raj", "email": "raj@gmail.com", "password": "secret123" }
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody Map<String, String> body) {
        userService.registerUser(
                body.get("name"),
                body.get("email"),
                body.get("password")
        );
        return ResponseEntity.ok("Registration successful");
    }

    // POST /api/auth/login
    // Body: { "email": "raj@gmail.com", "password": "secret123" }
    // Returns: the JWT token string
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> body) {
        // Step 1: verify credentials - throws if wrong email/password
        User user = userService.loginUser(
                body.get("email"),
                body.get("password")
        );
     
        String token = jwtUtil.generateToken(user.getEmail());        
        return ResponseEntity.ok(Map.of("token", token));
    }
}
