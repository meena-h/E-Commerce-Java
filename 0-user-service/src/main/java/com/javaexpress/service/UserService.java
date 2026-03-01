package com.javaexpress.service;

import java.util.List;

import com.javaexpress.dto.UserDto;

public interface UserService {

	UserDto save(UserDto userDto);
	UserDto findById(Integer userId);
	UserDto update(Integer userId,UserDto user);
	UserDto findByUsername(String username);
	List<UserDto> findAll();
}
// UserService userSErvice = new UserServiceImpl();