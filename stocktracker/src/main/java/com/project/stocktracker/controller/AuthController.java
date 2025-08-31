package com.project.stocktracker.controller;

import com.project.stocktracker.dto.*;
import com.project.stocktracker.model.Role;
import com.project.stocktracker.model.User;
import com.project.stocktracker.repository.RoleRepository;
import com.project.stocktracker.repository.UserRepository;
import com.project.stocktracker.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @PostMapping("/register")
    public ApiResponse register(@RequestBody RegisterRequest request) {
        // check if username exists
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return new ApiResponse("Username already exists", false);
        }

        // check if email exists
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return new ApiResponse("Email already exists", false);
        }

        Role role = roleRepository.findByName("ROLE_USER")
                .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_USER").build()));

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())   // ✅ saving email
                .password(passwordEncoder.encode(request.getPassword()))
                .roles(Collections.singleton(role))
                .build();

        userRepository.save(user);
        return new ApiResponse("User registered successfully", true);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        User user = userRepository.findByUsername(request.getUsernameOrEmail())
                .orElseGet(() -> userRepository.findByEmail(request.getUsernameOrEmail())
                        .orElseThrow(() -> new RuntimeException("Invalid credentials")));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtService.generateToken(user.getUsername()); // ✅ real JWT
        return new AuthResponse(token);
    }

}
