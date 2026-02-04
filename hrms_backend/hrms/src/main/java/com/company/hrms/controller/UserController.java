package com.company.hrms.controller;


import com.company.hrms.entity.User;
import com.company.hrms.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
//@CrossOrigin(origins = "http://localhost:3000")
public class UserController {
    private final UserRepository repo;

    public UserController(UserRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/create")
    public User createUser(@RequestBody User user) {
        // optionally hash password later
        return repo.save(user);
    }
}
