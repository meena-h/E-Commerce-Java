package com.javaexpress.auth.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.javaexpress.auth.dto.AuthRequest;
import com.javaexpress.auth.dto.AuthResponse;
import com.javaexpress.exception.InvalidCredentialException;
import com.javaexpress.user.dto.UserDto;
import com.javaexpress.user.feign.UserFeignClient;
import com.javaexpress.user.jwt.JwtUtil;

@Service
public class AuthService {

	@Autowired
	private UserFeignClient userFeignClient;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	public AuthResponse authenticate(AuthRequest request) {
		UserDto userDto = userFeignClient.getUserByUsername(request.getUsername());
		
		if(!passwordEncoder.matches(request.getPassword(), userDto.getCredential().getPassword())) {
			throw new InvalidCredentialException("Username or Password is incorrect");
		}
		Map<String, Object> claims = new HashMap<>();
		claims.put("firstName", userDto.getFirstName());
		claims.put("lastName", userDto.getLastName());
		claims.put("email", userDto.getEmailAddress());
		claims.put("phone", userDto.getContact());
		claims.put("roles", List.of(userDto.getCredential().getRoleBasedAuthority()));
		String token = jwtUtil.generateToken(userDto,claims);
		
		return new AuthResponse(token);
	}
	
}


// 401 -  
// 403- valid user but no permission