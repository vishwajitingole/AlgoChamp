package com.amzalgochamp.server.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.amzalgochamp.server.dto.AuthResponse;
import com.amzalgochamp.server.dto.LoginRequest;
import com.amzalgochamp.server.dto.RegisterRequest;
import com.amzalgochamp.server.model.User;
import com.amzalgochamp.server.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public AuthResponse register(RegisterRequest req) {

        if (userRepository.findByEmail(req.email).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        User user = new User(
                req.name,
                req.email,
                encoder.encode(req.password),
                "USER");

        userRepository.save(user);

        AuthResponse res = new AuthResponse();
        res.message = "User registered successfully";
        res.token = null;

        return res;
    }

    public AuthResponse login(LoginRequest req) {

        User user = userRepository.findByEmail(req.email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(req.password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        AuthResponse res = new AuthResponse();
        res.message = "Login successful";
        res.token = "dummy-token"; // JWT later

        return res;
    }
}