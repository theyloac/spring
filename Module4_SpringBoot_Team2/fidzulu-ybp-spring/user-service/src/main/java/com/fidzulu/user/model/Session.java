package com.fidzulu.user.model;

import com.fidzulu.common.enums.EventType;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

/**
 * Represents a user session, such as a login or activity event.
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString(of = {"token", "userId", "eventType"})
@EqualsAndHashCode(of = "token")
public class Session {

    @NonNull private String token;
    @NonNull private Integer userId;
    @NonNull private LocalDateTime createdAt;
    @Setter private long expiresAt;
    @NonNull private EventType eventType;
    @NonNull private String callerIp;

    public Session(@NonNull String token, @NonNull Integer userId, long expiresAt,
                   @NonNull EventType eventType, @NonNull String callerIp) {
        this(token, userId, LocalDateTime.now(), expiresAt, eventType, callerIp);
    }

    public boolean isExpired() {
        return System.currentTimeMillis() > expiresAt;
    }

    public void expire() {
        this.expiresAt = System.currentTimeMillis();
    }
}
