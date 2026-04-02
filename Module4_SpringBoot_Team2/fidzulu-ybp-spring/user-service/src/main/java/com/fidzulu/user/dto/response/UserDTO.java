package com.fidzulu.user.dto.response;

import com.fidzulu.common.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Data Transfer Object for User — excludes sensitive fields like passwordHash.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Integer userId;
    @NonNull private String firstName;
    @NonNull private String lastName;
    @NonNull private String username;
    @NonNull private String email;
    @NonNull private Role role;
    private LocalDateTime startDate;
    private LocalDateTime lastLogin;
    private boolean isActive;
}
