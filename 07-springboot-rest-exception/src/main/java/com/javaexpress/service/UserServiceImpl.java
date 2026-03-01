package com.javaexpress.service;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javaexpress.dto.UserDto;
import com.javaexpress.exception.UserNotFoundException;
import com.javaexpress.models.User;
import com.javaexpress.repository.UserRepository;

@Service 
public class UserServiceImpl implements UserService{
	
	Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDto save(UserDto userDto) {
		log.info("UserController :: UserServiceImpl {}",userDto.getEmailAddress());
		
		// input data to entity
		User user = new User();
		user.setEmail(userDto.getEmailAddress());
		user.setFirstName(userDto.getFname());
		user.setLastName(userDto.getLname());
		user.setPhone(userDto.getPhone());
		
		// TODO : @query in jpa (need to explain)
		// verify in db 
		// if not exits - create user
		// if exits - throw recordalreadyexistaction
		User dbUser = userRepository.save(user);
		
		// entity to userdto
		UserDto result = new UserDto();
		result.setEmailAddress(dbUser.getEmail());
		result.setFname(dbUser.getFirstName());
		result.setLname(dbUser.getLastName());
		result.setPhone(dbUser.getPhone());
		result.setUserId(dbUser.getUserId());
		
		return result; // creating
	}

	@Override
	public User findById(Integer userId) {
		Optional<User> optional = userRepository.findById(userId);
		if(optional.isPresent()) {
			return optional.get();
		}else {
			throw new UserNotFoundException("User Not Found in DB");
		}
	}
	
	public User findByIdUsingJava8(Integer userId) {
		return userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("User Not Found in DB"));
	}

	@Override
	public User update(Integer userId, User user) {
		User dbUser = findById(userId);
		
		dbUser.setFirstName(user.getFirstName());
		dbUser.setLastName(user.getLastName());
		dbUser.setEmail(user.getEmail());
		dbUser.setPhone(user.getPhone());
		
		userRepository.save(dbUser); // updating the record in db
		
		return dbUser;
	}

	@Override
	public void deletedBy(Integer userId) {
		// TODO Auto-generated method stub
		User dbUser = findById(userId);
		userRepository.deleteById(dbUser.getUserId());
	}

	
	
	
}
