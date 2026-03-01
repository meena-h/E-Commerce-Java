package com.javaexpress.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.javaexpress.dto.AuditLog;

@Service
public class AuditAsyncPublisher {

	@Autowired
	private KafkaTemplate<String, AuditLog> kafkaTemplate;
	
	public void publichEvent(AuditLog auditLog) {
		kafkaTemplate.send("audit-topic",auditLog);
	}
	
}
