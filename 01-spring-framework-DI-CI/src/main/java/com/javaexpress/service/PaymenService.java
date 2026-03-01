package com.javaexpress.service;

import com.javaexpress.AppConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class PaymenService {

	@Autowired
	@Qualifier("UPIPayment")
	private PaymentProcessor processor;

   
//	@Autowired
//	public PaymenService(PaymentProcessor processor) {
//		super();
//		this.processor = processor;
//	}

	public void makePayment(double amount) {
		if(processor !=  null) {
			processor.pay(amount);
		}else {
			System.out.println("No Payment Gateway set");
		}
	}
//
//	public PaymentProcessor getProcessor() {
//		return processor;
//	}

	//@Autowired
//	public void setProcessor(PaymentProcessor processor) {
//		System.out.println("setProcessor");
//		this.processor = processor;
//	}
}
