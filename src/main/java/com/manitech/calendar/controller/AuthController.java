package com.manitech.calendar.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.manitech.calendar.dto.AuthResponse;
import com.manitech.calendar.dto.LoginDto;
import com.manitech.calendar.dto.UserDto;
import com.manitech.calendar.entity.User;
import com.manitech.calendar.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@Valid @RequestBody UserDto userDto){
        User created = userService.registerUser(userDto);
        // Avoid returning password value (it's @JsonIgnore, but double-safe)
        created.setPassword(null);
        return ResponseEntity.ok(created);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginDto loginDto){
        String token = userService.loginUser(loginDto);
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
