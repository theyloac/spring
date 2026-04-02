package com.fidzulu.user.dto.response;

import com.fidzulu.common.enums.EventType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Data Transfer Object for Session.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SessionDTO {

    @NonNull private Integer userId;
    @NonNull private LocalDateTime createdAt;
    private long expiresAt;
    @NonNull private EventType eventType;
    @NonNull private String callerIp;

    public boolean isExpired() {
        return System.currentTimeMillis() > expiresAt;
    }
}
