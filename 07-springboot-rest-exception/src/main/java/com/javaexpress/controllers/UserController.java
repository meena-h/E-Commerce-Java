package com.javaexpress.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.javaexpress.dto.UserDto;
import com.javaexpress.models.User;
import com.javaexpress.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
	
	Logger log = LoggerFactory.getLogger(UserController.class);

	@Autowired
	private UserService userService;
	
	@PostMapping(consumes = "application/json", produces = "application/json")
	@ResponseStatus(code = HttpStatus.CREATED) // 201
	@Operation(description = "Create a new user in database",summary = "Create a new user in database")
	public UserDto createUser(@Valid @RequestBody UserDto userDto) {
		log.info("UserController :: createUser {}",userDto.getEmailAddress());
		return userService.save(userDto);
		//return new ResponseEntity<>(errorAPI,HttpStatus.CREATED);
	}
	
	@GetMapping(value = "/{userId}", produces = "application/json")
	@Operation(description = "Fetch User information from Database")
	public User fetchUser(@PathVariable Integer userId) {
		log.info("UserController :: fetchUser for {} ",userId);
		return userService.findById(userId);
	}
	
	@PutMapping(value = "/{userId}", consumes = "application/json", produces = "application/json")
	@Operation(description = "Update User information in Database for existing User")
	public User update(@PathVariable Integer userId,@Valid @RequestBody User inputUser) {
		log.info("UserController :: update for {} {}",userId,inputUser.getEmail());
		return userService.update(userId, inputUser);
	}
	
	@DeleteMapping("/{userId}")
	@Operation(description = "Delete User from database (Dangerous Operation) - Dont perform")
	@ResponseStatus(code = HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Integer userId) {
		log.info("UserController :: delete for {}",userId);
		userService.deletedBy(userId);
	}
	
}
