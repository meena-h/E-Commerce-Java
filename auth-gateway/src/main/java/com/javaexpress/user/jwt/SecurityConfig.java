package com.javaexpress.user.jwt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.javaexpress.user.dto.RoleBasedAuthority;

import lombok.extern.slf4j.Slf4j;

@Configuration
@Slf4j
public class SecurityConfig {
	
	@Autowired
	private JwtRequestFilter jwtRequestFilter;

	@Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		
		// users/ - permitaAll 
		// api/authenticatie - permitAll
		
		// products - create update delete - admin
		
		// product  fetch - admin|  user
		
		// payments or order - authenticated 
		
		http.cors(cors -> cors.disable())
		   .csrf(csrf -> csrf.disable())
		   .authorizeHttpRequests(auth -> auth 
				   
				   .requestMatchers("/api/auth/**").permitAll()
				   .requestMatchers("/api/users/**").permitAll()
				   
				   .requestMatchers(HttpMethod.POST, "/api/products/**").hasRole(RoleBasedAuthority.ROLE_ADMIN.getRole())
				   .requestMatchers(HttpMethod.PUT, "/api/products/**").hasRole(RoleBasedAuthority.ROLE_ADMIN.getRole())
				   .requestMatchers(HttpMethod.DELETE, "/api/products/**").hasRole(RoleBasedAuthority.ROLE_ADMIN.getRole())
				   
				   .requestMatchers(HttpMethod.GET, "/api/products/**")
				   		.hasAnyRole(RoleBasedAuthority.ROLE_USER.getRole(),RoleBasedAuthority.ROLE_ADMIN.getRole())
				   
				   .requestMatchers("/api/payments/**").authenticated()
				   .requestMatchers("/api/orders/**").authenticated()
				   
				   .requestMatchers("/api/**")
				   		.hasAnyRole(RoleBasedAuthority.ROLE_USER.getRole(),RoleBasedAuthority.ROLE_ADMIN.getRole())
				   		
				   	.anyRequest().authenticated()
				   
				   )
		   		.addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);
		
		
		
        return http.build();
    }
}
