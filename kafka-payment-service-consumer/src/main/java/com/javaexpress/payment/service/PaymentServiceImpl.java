package com.javaexpress.payment.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.javaexpress.payment.dto.PaymentCreatedEvent;
import com.javaexpress.payment.dto.PaymentRequestDTO;
import com.javaexpress.payment.dto.PaymentResponseDTO;
import com.javaexpress.payment.dto.UserDto;
import com.javaexpress.payment.feignclients.UserFeignClient;
import com.javaexpress.payment.models.Payment;
import com.javaexpress.payment.repository.PaymentRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PaymentServiceImpl implements PaymentService{

	@Autowired
	private PaymentRepository paymentRepository;
	
	@Autowired
	private UserFeignClient userFeignClient;
	
	@Autowired
	private UserIntegrationService userIntegrationService; // Inject new Service
	
	@Autowired
	private KafkaTemplate<String, PaymentCreatedEvent> kafkaTemplate;

	@Override
	public PaymentResponseDTO processPayment(PaymentRequestDTO request) {
		log.info("PaymentServiceImpl processPayment {}",request.getUserId());
		UserDto userDto = userIntegrationService.fetchUser(request); // will trigger circuitbreaker
		log.info("PaymentServiceImpl User API Success {}",userDto.getEmailAddress());

		Payment payment = new Payment();
		BeanUtils.copyProperties(request, payment);
		payment.setStatus("SUCCESS");
		
		var dbPayment = paymentRepository.save(payment);
		
		PaymentCreatedEvent event = new PaymentCreatedEvent();
		event.setAmount(request.getAmount());
		event.setOrderId(request.getOrderId());
		event.setPaymentId(dbPayment.getId());
		event.setStatus(dbPayment.getStatus());
		event.setUserId(request.getUserId());
		
		kafkaTemplate.send("payment-events",event.getOrderId().toString(),event);
		
		return mapToDto(payment,userDto);
	}
	
	private PaymentResponseDTO mapToDto(Payment payment,UserDto userDto) {
		log.info("PaymentResponseDTO returning API Response");
		PaymentResponseDTO response = new PaymentResponseDTO();
		BeanUtils.copyProperties(payment, response);
		response.setPaymentId(payment.getId());
		response.setUserDto(userDto);
		return response;
	}
	
	
}
