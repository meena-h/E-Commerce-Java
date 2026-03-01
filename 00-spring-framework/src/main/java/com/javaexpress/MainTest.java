package com.javaexpress;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainTest {

	public static void main(String[] args) {
		// IOC Container
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		Car car = (Car)context.getBean("car");
		car.drive();
		System.out.println(car);
		
		Car car1 = (Car)context.getBean("car");
		System.out.println(car);
	}
}
