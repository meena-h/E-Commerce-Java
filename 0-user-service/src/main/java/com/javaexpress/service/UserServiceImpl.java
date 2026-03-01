package com.javaexpress.service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.javaexpress.dto.UserDto;
import com.javaexpress.exception.UserNotFoundException;
import com.javaexpress.mappers.UserMapper;
import com.javaexpress.models.Credential;
import com.javaexpress.models.User;
import com.javaexpress.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UserServiceImpl implements UserService{

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private UserMapper userMapper;
	
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	@Transactional
	public UserDto save(UserDto userDto) {
		
		User user = userMapper.toEntity(userDto);
		Credential credential = user.getCredential();
		//TODO : we are providing original password in db but we need to store in encoded password
		String originalPassword = credential.getPassword();
		String encodedPassword = passwordEncoder.encode(originalPassword);
		credential.setPassword(encodedPassword);
		
		
		// BiDirectional
		credential.setUser(user); 
		User dbUser = userRepository.save(user);
		
		return userMapper.toDto(dbUser);
	}

	@Override
	public UserDto findById(Integer userId) {
		log.info("UserServiceImpl findById");
		return userRepository.findById(userId).map(userMapper::toDto)
			   .orElseThrow(() -> new RuntimeException("User Not found in Db"));
	}

	@Override
	public UserDto update(Integer userId, UserDto user) {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public UserDto findByUsername(String username) {
		log.info("UserService :: findByUsername({})", username);
		return userRepository.findByCredentialUsername(username).map(userMapper::toDto)
				.orElseThrow(() -> new UserNotFoundException("User with username '" + username + "' not found."));
	}
	
	@Override
	public List<UserDto> findAll() {
		return userRepository.findAll().stream().sorted(Comparator.comparing(User::getUserId)).map(userMapper::toDto)
				.collect(Collectors.toList());
	}
	
}
