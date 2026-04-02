package com.fidzulu.audit.model;

import com.fidzulu.common.enums.AuditOperation;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.ToString;

import java.time.LocalDateTime;

/**
 * Immutable audit log entry recording a state change in the system.
 * Signatures are already ID-friendly (String tableName, Long entityId, Integer userId).
 */
@Getter
@ToString(of = {"logId", "tableName", "operation", "entityId"})
@EqualsAndHashCode(of = "logId")
@NoArgsConstructor
public class AuditLog {

    private Long logId;
    private String tableName;
    private AuditOperation operation;
    private Long entityId;
    private Integer userId;
    private String oldValue;
    private String newValue;
    private LocalDateTime timestamp;

    /** Use when creating a new entry. */
    public AuditLog(@NonNull String tableName, @NonNull AuditOperation operation,
                    @NonNull Long entityId, @NonNull Integer userId,
                    String oldValue, String newValue) {
        this.tableName = tableName;
        this.operation = operation;
        this.entityId = entityId;
        this.userId = userId;
        this.oldValue = oldValue;
        this.newValue = newValue;
        this.timestamp = LocalDateTime.now();
    }

    /** Use when loading from the database. */
    public AuditLog(@NonNull Long logId, @NonNull String tableName, @NonNull AuditOperation operation,
                    @NonNull Long entityId, @NonNull Integer userId,
                    String oldValue, String newValue, @NonNull LocalDateTime timestamp) {
        this.logId = logId;
        this.tableName = tableName;
        this.operation = operation;
        this.entityId = entityId;
        this.userId = userId;
        this.oldValue = oldValue;
        this.newValue = newValue;
        this.timestamp = timestamp;
    }
}
