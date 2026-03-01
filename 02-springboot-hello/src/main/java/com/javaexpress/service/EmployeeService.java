package com.javaexpress.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

//@Component
public class EmployeeService {
	
	@Autowired
	private RestTemplate restTemplate ;

	public EmployeeService() {
		// TODO Auto-generated constructor stub
		System.out.println("EmployeeService invoked ");
	}
}
