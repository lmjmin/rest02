package com.example.rest02.dto;

import lombok.Data;

@Data
public class LoginRequest {
	private String username;
	private String password;
}
