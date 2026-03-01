package com.javaexpress.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.javaexpress.model.AuditLog;

public interface AuditLogRepository extends MongoRepository<AuditLog, String>{

}
