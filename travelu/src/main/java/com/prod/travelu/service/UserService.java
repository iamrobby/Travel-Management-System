package com.prod.travelu.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.prod.travelu.entity.User;
import com.prod.travelu.repo.UserRepository;
import java.util.List;

@Service
public class UserService {
	private final UserRepository userRepository;
	private final BCryptPasswordEncoder passwordEncoder;
	
	public UserService(UserRepository userRepository)
	{
		this.userRepository=userRepository;
		
	   this.passwordEncoder = new BCryptPasswordEncoder();
}

// ---- REGISTRATION ----
public User registerUser(String name, String email, String password) {

    // Rule 1: email must not already be taken
    if (userRepository.existsByEmail(email)) {
        throw new RuntimeException("Email already registered: " + email);
    }

    // Rule 2: hash the password BEFORE saving - never save plain text
    String hashedPassword = passwordEncoder.encode(password);

    // Build the User object with the hashed password, not the raw one
    User newUser = new User(name, email, hashedPassword);

    return userRepository.save(newUser);
}

// ---- LOGIN (Step A: verify credentials only, no JWT yet) ----
// In Step B we'll extend this to return a JWT token instead of just the User
public User loginUser(String email, String password) {

    // Step 1: find the user by email - throws if not found
    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("No account found with email: " + email));

    // Step 2: compare the typed password against the stored hash
    // passwordEncoder.matches() hashes the raw input and compares - never decrypts
    boolean passwordMatches = passwordEncoder.matches(password, user.getPassword());

    if (!passwordMatches) {
        throw new RuntimeException("Incorrect password");
    }

    return user;
}

// ---- OTHER UTILITY METHODS ----

public User getUserById(Long id) {
    return userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
}
public User getUserByEmail(String email)
{
	return userRepository.findByEmail(email)
			.orElseThrow(() -> new RuntimeException("Email not Found" + email));
}

public List<User> getAllUsers() {
    return userRepository.findAll();
}
}