package com.company.hrms.service;


import com.company.hrms.entity.User;
import com.company.hrms.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    private final UserRepository repo;

    public AuthService(UserRepository repo) {
        this.repo = repo;
    }

    public User login(String username, String password) {
        // Find the user by username
        Optional<User> optionalUser = repo.findByUsername(username);

        if (optionalUser.isEmpty()) {
            throw new IllegalArgumentException("Invalid user"); // better exception
        }

        User user = optionalUser.get();

        // Check password
        // If using plaintext now
        if (!user.getPassword().equals(password)) {
            throw new IllegalArgumentException("Invalid password");
        }

        // Optional: check role here if needed
        // String role = user.getRole(); // ADMIN / EMPLOYEE

        return user;
    }

}
