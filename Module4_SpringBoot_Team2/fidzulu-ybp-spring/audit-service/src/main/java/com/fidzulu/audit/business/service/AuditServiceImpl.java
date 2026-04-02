package com.fidzulu.audit.business.service;

import com.fidzulu.audit.model.AuditLog;

import java.util.Collections;
import java.util.List;

public class AuditServiceImpl implements AuditService {

    @Override
    public void log(AuditLog entry) {
        // TODO: persist audit log entry
    }

    @Override
    public List<AuditLog> getByEntity(String tableName, Long entityId) {
        return Collections.emptyList();
    }

    @Override
    public List<AuditLog> getByUser(Integer userId) {
        return Collections.emptyList();
    }
}
