package com.javaexpress.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.javaexpress.model.AuditLog;
import com.javaexpress.service.AuditService;

@RestController
@RequestMapping("/api/auditlog")
public class AuditController {

	@Autowired
	private AuditService auditService;
	
	@PostMapping
	public void createAuditLog(@RequestBody AuditLog auditLog) {
		auditService.createAuditLog(auditLog);
	}
}


