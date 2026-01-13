package com.example.springBoot_Application.controller;

import com.example.springBoot_Application.DTO.UserRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @PostMapping("/register")
    public String registerUser(@Valid @RequestBody UserRequest request) {
        return "User registered successfully";
    }
}
