package com.javaexpress.user.jwt;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.security.core.GrantedAuthority;

import com.javaexpress.user.dto.UserDto;

import io.jsonwebtoken.Claims;

public interface JwtUtil {

	String generateToken(UserDto userDto,Map<String, Object> claims);
	Claims extractClaims(String token);
	String extractUsername(String token);
	Date extractExpiration(String token);
	Boolean validateToken(String token,String username);
	List<GrantedAuthority> extractRolesFromClaims(Claims claims);
	
}
