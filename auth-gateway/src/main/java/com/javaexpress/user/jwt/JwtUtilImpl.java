package com.javaexpress.user.jwt;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.javaexpress.user.dto.UserDto;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class JwtUtilImpl implements JwtUtil {
	
	@Value("${jwtSecret}")
	private String secret;

	@Override
	public String generateToken(UserDto userDto,Map<String, Object> claims) {
		return Jwts.builder()
				.setClaims(claims)
				.setSubject(userDto.getCredential().getUsername())
				.setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis()+ 120*1000)) // 2 min token will expire
				.signWith(SignatureAlgorithm.HS256, secret.getBytes())
				.compact();
	}

	
	public Claims extractClaims(String token) {
		return Jwts.parser().setSigningKey(secret.getBytes()).parseClaimsJws(token).getBody();
	}


	@Override
	public String extractUsername(String token) {
		Claims claims = extractClaims(token);
		return claims.getSubject();
	}


	@Override
	public Date extractExpiration(String token) {
		Claims claims = extractClaims(token);
		return claims.getExpiration();
	}
	
	public Boolean isTokenExpired(String token) {
		Date expiration = extractExpiration(token);
		return expiration.before(new Date());
	}


	@Override
	public Boolean validateToken(String token, String inputUsername) {
		// TODO Auto-generated method stub
		String username = extractUsername(token);
		return username.equals(inputUsername) && !isTokenExpired(token);
	}


	@Override
	public List<GrantedAuthority> extractRolesFromClaims(Claims claims) {
		List<String> list = claims.get("roles",List.class);
		return list.stream()
					.map(role -> new SimpleGrantedAuthority(role))
					.collect(Collectors.toList());
	}
	
	
	
	
}
