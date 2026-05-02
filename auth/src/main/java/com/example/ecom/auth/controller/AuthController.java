package com.example.ecom.auth.controller;

import com.example.ecom.auth.dto.AuthResponse;
import com.example.ecom.auth.dto.LoginRequest;
import com.example.ecom.auth.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

  private final AuthService service;

  public AuthController(AuthService service) {
    this.service = service;
  }

  @PostMapping("/login")
  public AuthResponse login(@RequestBody LoginRequest request) {
    return new AuthResponse(service.login(request.getUsernameOrEmail(), request.getPassword()));
  }
}
