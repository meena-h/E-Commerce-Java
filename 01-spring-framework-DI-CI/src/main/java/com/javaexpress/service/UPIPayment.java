package com.javaexpress.service;

import org.springframework.stereotype.Component;

@Component
public class UPIPayment implements PaymentProcessor {

	public UPIPayment() {
		// TODO Auto-generated constructor stub
		System.out.println("UPIPayment Default Constructor");
	}
	
	@Override
	public void pay(double amount) {
		System.out.println("Paid "+amount+" using UPIPayment card");
	}

	
}
