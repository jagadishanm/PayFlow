package com.payflow.user.controller;

import com.payflow.user.dto.RegisterRequest;
import com.payflow.user.dto.RegisterResponse;
import com.payflow.user.service.UserService;
import com.payflow.user.dto.LoginRequest;
import com.payflow.user.dto.LoginResponse;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> registerCustomer(
            @Valid @RequestBody RegisterRequest request) {

        RegisterResponse response = userService.registerCustomer(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        LoginResponse response = userService.login(request);

        return ResponseEntity.ok(response);
    }

}