package com.javaexpress.service;

import com.javaexpress.models.User;

public interface UserService {

	User save(User user);
	User findById(Integer userId);
	User update(Integer userId,User user);
	void deletedBy(Integer userId);
}
// UserService userSErvice = new UserServiceImpl();