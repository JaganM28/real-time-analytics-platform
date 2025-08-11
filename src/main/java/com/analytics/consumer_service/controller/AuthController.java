package com.analytics.consumer_service.controller;

import com.analytics.consumer_service.dto.LoginRequest;
import com.analytics.consumer_service.dto.LoginResponse;
import com.analytics.consumer_service.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Autowired
    public AuthController(JwtService jwtService, AuthenticationManager authenticationManager) {
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest loginRequest) {
        // This line uses Spring Security to validate the username and password.
        // It checks against the credentials we set in application.properties.
        // If credentials are bad, it will throw an exception.
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.username(), loginRequest.password())
        );

        // If authentication is successful, we generate a JWT.
        String token = jwtService.generateToken(authentication.getName());

        // We return the token in our response object.
        return new LoginResponse(token);
    }
}