package com.fidzulu.audit.business.service;

import com.fidzulu.audit.model.AuditLog;

import java.util.List;

public interface AuditService {
    void log(AuditLog entry);
    List<AuditLog> getByEntity(String tableName, Long entityId);
    List<AuditLog> getByUser(Integer userId);
}
