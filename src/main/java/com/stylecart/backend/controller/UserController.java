package com.stylecart.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.stylecart.backend.dto.LoginRequest;
import com.stylecart.backend.entity.User;
import com.stylecart.backend.service.UserService;
import jakarta.validation.Valid;
import com.stylecart.backend.dto.RegisterRequest;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;

   

    @PostMapping("/register")
    public User registerUser(
            @Valid
            @RequestBody RegisterRequest request) {

        return userService.registerUser(request);
    }
    @PostMapping("/login")
    public String loginUser(@RequestBody LoginRequest loginRequest) {

        return userService.loginUser(
                loginRequest.getEmail(),
                loginRequest.getPassword()
        );
    }
}