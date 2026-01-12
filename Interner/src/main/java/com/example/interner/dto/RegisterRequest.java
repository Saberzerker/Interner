package com.example.interner.dto;

import com.example.interner.model.Role;
import lombok.Data;

@Data
public class RegisterRequest
{
    private String username;
    private String password;
    private Role role;
}
