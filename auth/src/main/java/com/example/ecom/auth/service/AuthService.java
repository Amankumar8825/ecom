package com.example.ecom.auth.service;

import org.springframework.stereotype.Service;

@Service
public class AuthService {

  public String login(String usernameOrEmail, String password) {
    return "Login successful";
  }
}
