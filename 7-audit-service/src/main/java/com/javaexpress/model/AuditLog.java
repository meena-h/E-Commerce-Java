package com.javaexpress.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "auditlogs")
@Setter
@Getter
@NoArgsConstructor
public class AuditLog {

	@Id
	private String id; // _id
	
	private String serviceName; // order-service,oayment-service
	
	private Long userId; 
	
	private String eventName ; // order-created,payment-created
	
	private LocalDateTime createdAt = LocalDateTime.now();
	
}
