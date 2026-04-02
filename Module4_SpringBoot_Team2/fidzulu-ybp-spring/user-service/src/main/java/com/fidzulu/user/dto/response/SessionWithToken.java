package com.fidzulu.user.dto.response;

import com.fidzulu.common.enums.EventType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

/**
 * Session DTO that includes the authentication token — sent to client after login.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SessionWithToken extends SessionDTO {

    @NonNull private String token;

    public SessionWithToken(@NonNull String token, @NonNull Integer userId,
                            @NonNull LocalDateTime createdAt, long expiresAt,
                            @NonNull EventType eventType, @NonNull String callerIp) {
        super(userId, createdAt, expiresAt, eventType, callerIp);
        this.token = token;
    }
}
