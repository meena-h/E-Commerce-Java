package com.javaexpress;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.javaexpress.service.PaymenService;

public class MainTest {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		PaymenService paymenService = context.getBean(PaymenService.class);
		paymenService.makePayment(500);
		
		
	}
}
