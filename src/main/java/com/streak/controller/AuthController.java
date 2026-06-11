package com.streak.controller;

import com.streak.entity.User;
import com.streak.service.UserService;
import com.streak.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService service;

    // 🔥 THIS LINE MISSING BEFORE
    private final UserRepository repo;

    // ✅ REGISTER
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.register(user);
    }

    // ✅ LOGIN
    @PostMapping("/login")
    public User login(@RequestBody User user) {
        return service.login(user.getEmail(), user.getPassword());
    }

    // ✅ GET USERS
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return repo.findAll();
    }
}