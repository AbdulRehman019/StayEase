package com.abd.stayease.controller;

import com.abd.stayease.dto.AuthRequest;
import com.abd.stayease.dto.AuthResponse;
import com.abd.stayease.dto.UserResponse;
import com.abd.stayease.security.CustomUserDetailsService;
import com.abd.stayease.security.JwtService;
import com.abd.stayease.service.IUserService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final IUserService userService;
    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;
    private final AuthenticationManager authenticationManager;

    public AuthController(IUserService userService, JwtService jwtService,
                          CustomUserDetailsService userDetailsService, AuthenticationManager authenticationManager) {
        this.userService = userService;
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/sign-up")
    public AuthResponse registerUser(@RequestBody AuthRequest authRequest) {
        UserResponse userResponse = userService.createUser(authRequest);
        UserDetails userDetails = userDetailsService.loadUserByUsername(authRequest.getEmail());
        String token = jwtService.generateToken(userDetails);

        return new AuthResponse(token);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest authRequest) {
        // 1️⃣ Authenticate user (password check happens here)
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authRequest.getEmail(),
                        authRequest.getPassword()
                )
        );

        // 2️⃣ Load UserDetails
        UserDetails userDetails =
                userDetailsService.loadUserByUsername(authRequest.getEmail());

        // 3️⃣ Generate JWT with roles
        String token = jwtService.generateToken(userDetails);

        return new AuthResponse(token);
    }
}
