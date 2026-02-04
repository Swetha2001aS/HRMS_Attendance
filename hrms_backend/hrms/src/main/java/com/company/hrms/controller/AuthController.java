package com.company.hrms.controller;


import com.company.hrms.dto.LoginRequestDto;
import com.company.hrms.entity.User;
import com.company.hrms.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
//@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {
    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDto dto) {
        try {
            User user = service.login(dto.getUsername(), dto.getPassword());
            return ResponseEntity.ok(user);
        } catch (RuntimeException e) {
            // return 400 instead of 500
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }
}
