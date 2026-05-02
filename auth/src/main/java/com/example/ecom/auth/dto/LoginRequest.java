package com.example.ecom.auth.dto;

import lombok.Getter;

@Getter
public class LoginRequest {
  private String usernameOrEmail;
  private String password;
}
