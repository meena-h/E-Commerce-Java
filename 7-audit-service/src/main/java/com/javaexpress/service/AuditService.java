package com.javaexpress.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javaexpress.model.AuditLog;
import com.javaexpress.repository.AuditLogRepository;

@Service
public class AuditService {

	@Autowired
	private AuditLogRepository auditLogRepository;
	
	public void createAuditLog(AuditLog auditLog) {
		auditLogRepository.save(auditLog);
	}
}
