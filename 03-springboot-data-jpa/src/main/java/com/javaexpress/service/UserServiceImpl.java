package com.javaexpress.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javaexpress.models.User;
import com.javaexpress.repository.UserRepository;

@Service 
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public User save(User user) {
		return userRepository.save(user); // creating
	}

	@Override
	public User findById(Integer userId) {
		Optional<User> optional = userRepository.findById(userId);
		if(optional.isPresent()) {
			return optional.get();
		}else {
			throw new RuntimeException("User Not Found in DB");
		}
	}
	
	public User findByIdUsingJava8(Integer userId) {
		return userRepository.findById(userId)
				.orElseThrow(() -> new RuntimeException("User Not Found in DB"));
	}

	@Override
	public User update(Integer userId, User user) {
		User dbUser = findById(userId);
		
		dbUser.setFirstName(user.getFirstName());
		dbUser.setLastName(user.getLastName());
		dbUser.setEmail(user.getEmail());
		
		userRepository.save(dbUser); // updating the record in db
		
		return dbUser;
	}

	@Override
	public void deletedBy(Integer userId) {
		// TODO Auto-generated method stub
		userRepository.deleteById(userId);
	}

	
	
	
}
