package com.prod.travelu.controller;
import com.prod.travelu.entity.User;
import com.prod.travelu.service.UserService;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("api/users")
public class UserController {
	    private final UserService userService;

	    public UserController(UserService userService) {
	        this.userService = userService;
	    }

	    // GET /api/users/{id}
	    @GetMapping("/{id}")
	    public ResponseEntity<User> getUserById(@PathVariable Long id) {
	        return ResponseEntity.ok(userService.getUserById(id));
	    }

	    // GET /api/users  (admin use - list all users)
	    @GetMapping
	    public ResponseEntity<List<User>> getAllUsers() {
	        return ResponseEntity.ok(userService.getAllUsers());
	    }
	    
}
