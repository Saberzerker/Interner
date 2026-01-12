package com.example.interner.controller;

import com. example.interner.dto.AuthResponse;
import com.example. interner.dto.LoginRequest;
import com.example.interner.dto.RegisterRequest;
import com.example.interner.model.User;
import com.example.interner.security.JwtUtil;
import com.example.interner.service. UserService;
import org.springframework.beans.factory.annotation. Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework. security.core.userdetails. UserDetailsService;
import org. springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController
{
    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserDetailsService userDetailsService;

    @PostMapping("/register")
    public ResponseEntity<? > register(@RequestBody RegisterRequest registerRequest)
    {
        if (userService.existsByUsername(registerRequest. getUsername()))
        {
            return ResponseEntity.badRequest().body("Username already exists");
        }

        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setPassword(registerRequest. getPassword());  // Service will encode it
        user.setRole(registerRequest.getRole());

        userService.registerUser(user);

        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest)
    {
        try
        {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    )
            );

            UserDetails userDetails = userDetailsService.loadUserByUsername(loginRequest.getUsername());
            String token = jwtUtil.generateToken(userDetails);

            User user = userService. findByUsername(loginRequest.getUsername()).get();

            AuthResponse response = new AuthResponse(token, user.getUsername(), user.getRole().name());

            return ResponseEntity.ok(response);
        }
        catch (BadCredentialsException e)
        {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password");
        }
    }
}