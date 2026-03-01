package com.javaexpress.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import com.javaexpress.dto.UserDto;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UserServiceClient {

	@Autowired
	private RestTemplate restTemplate;
	
	@Value("${user.endpoint}")
	private String url;
	
	public UserDto createUser(UserDto userDto) {
		log.info("UserServiceClient {} ",userDto.getEmailAddress());
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setAccept(List.of(MediaType.APPLICATION_JSON));
		
		HttpEntity<UserDto> entity = new HttpEntity<>(userDto,headers);
		try {
			
			ResponseEntity<UserDto> responseEntity = restTemplate.exchange(url, HttpMethod.POST,entity,UserDto.class);
			return responseEntity.getBody();
			
		}catch(ResourceAccessException ex) {
			log.info("Network error {} ",ex.getMessage());
			throw new ResourceAccessException("Something went wrong Please after sometime");
		}
		catch(HttpClientErrorException | HttpServerErrorException ex) {
			log.info("Http error while creating user object ",ex.getStatusCode());
			throw new RuntimeException("");
		}catch(Exception ex) {
			log.info("Unexpected error {}",ex.getMessage());
			throw new RuntimeException();
		}
		
	}
}
