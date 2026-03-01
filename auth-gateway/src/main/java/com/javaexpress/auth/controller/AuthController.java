package com.javaexpress.auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.javaexpress.auth.dto.AuthRequest;
import com.javaexpress.auth.dto.AuthResponse;
import com.javaexpress.auth.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	@Autowired
	private AuthService authService;
	
	@PostMapping("/login")
	public AuthResponse auth(@RequestBody AuthRequest request) {
		return authService.authenticate(request);
	}
}
