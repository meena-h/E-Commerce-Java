package com.javaexpress.listener;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import com.javaexpress.model.AuditLog;
import com.javaexpress.service.AuditService;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class AuditKafkaListener {

	@Autowired
	private AuditService auditService;
	
	@KafkaListener(topics = "audit-topic",groupId = "audit-group")
	public void consume(@Payload AuditLog auditLog) {
		log.info("Payload Received audilog {}",auditLog.getEventName());
		auditService.createAuditLog(auditLog);
	}
	
	@KafkaListener(topics = "user-topic",groupId = "audit-group1")
	public void consume1(@Payload AuditLog auditLog) {
		log.info("Payload Received audilog {}",auditLog.getEventName());
		auditService.createAuditLog(auditLog);
	}
}
