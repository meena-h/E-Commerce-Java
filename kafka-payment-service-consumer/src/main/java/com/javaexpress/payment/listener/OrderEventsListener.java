package com.javaexpress.payment.listener;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

import com.javaexpress.payment.dto.OrderCreatedEvent;
import com.javaexpress.payment.dto.PaymentRequestDTO;
import com.javaexpress.payment.service.PaymentServiceImpl;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OrderEventsListener {

	@Autowired
	private PaymentServiceImpl paymentServiceImpl;
	
	@KafkaListener(topics = "order-events",groupId = "order-group")
	public void orderEventsListenerConsumer(@Payload OrderCreatedEvent event) {
		log.info("Received Order Event {}",event.getOrderId());
		
		PaymentRequestDTO request = new PaymentRequestDTO();
		request.setOrderId(event.getOrderId());
		request.setAmount(event.getAmount());
		request.setUserId(event.getUserId());
		
		paymentServiceImpl.processPayment(request);
	}
	
}
