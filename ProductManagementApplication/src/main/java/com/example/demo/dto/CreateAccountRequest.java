package com.example.demo.dto;

import lombok.Data;

@Data
public class CreateAccountRequest {
    private String username;
    private String firstname;
    private String email;
    private String password;
}

