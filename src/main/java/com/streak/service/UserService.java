package com.streak.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.streak.repository.UserRepository;
import com.streak.entity.User;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repo;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // ✅ REGISTER
    public User register(User user){

        // 🔥 VERY IMPORTANT
        user.setEmail(user.getEmail().trim().toLowerCase());

        // 🔐 encrypt password
        user.setPassword(encoder.encode(user.getPassword()));

        return repo.save(user);
    }

    // ✅ LOGIN
    public User login(String email, String password){

        // 🔥 IMPORTANT FIX
        String cleanEmail = email.trim().toLowerCase();

        User user = repo.findByEmail(cleanEmail);

        if(user != null && encoder.matches(password, user.getPassword())){
            return user;
        }

        return null;
    }
}