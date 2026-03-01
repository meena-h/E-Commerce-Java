package com.javaexpress.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Setter
@Getter
@NoArgsConstructor
public class AuditLog {

	private String id; // _id
	
	private String serviceName; // order-service,oayment-service
	
	private Long userId; 
	
	private String eventName ; // order-created,payment-created
	
	private LocalDateTime createdAt = LocalDateTime.now();
	
}
