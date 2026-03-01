package com.javaexpress.user.jwt;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.javaexpress.user.dto.UserDetailsImpl;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class JwtRequestFilter extends OncePerRequestFilter{

	@Autowired
	private JwtUtil jwtUtil;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		log.info("Auth Request Received in doFilterInternal");
		log.info("Request Path {}",request.getRequestURI());
		log.info("Http Method {} ",request.getMethod());
		
		String header = request.getHeader("Authorization");
		String jwtToken = null;
		String username = null;
		
		if(header!=null && header.contains("Bearer ")) {
			jwtToken = header.substring(7);
			username = jwtUtil.extractUsername(jwtToken);
		}
		
		if(username !=null) {
			Claims claims = jwtUtil.extractClaims(jwtToken);
			String firstName = claims.get("firstName",String.class);
			String lastName = claims.get("lastName",String.class);
			String email = claims.get("email",String.class);
			String phone = claims.get("phone",String.class);
			List<GrantedAuthority> roles = jwtUtil.extractRolesFromClaims(claims);
			// db call get the userinformation 
			
			// how to convert firstname lastname email phone author into userDetails
			UserDetails userDetails =  new UserDetailsImpl(username,firstName,lastName,phone,email,roles);
			
			if(jwtUtil.validateToken(jwtToken,username)) {
				UsernamePasswordAuthenticationToken obj = new UsernamePasswordAuthenticationToken(userDetails, null,roles);
				SecurityContextHolder.getContext().setAuthentication(obj);
			}
		}
		
		filterChain.doFilter(request, response);
	}

	
	// Bearer <jwtToken>
	
}
