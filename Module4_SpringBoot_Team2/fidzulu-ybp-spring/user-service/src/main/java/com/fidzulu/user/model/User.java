package com.fidzulu.user.model;

import com.fidzulu.common.enums.Role;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

/**
 * Represents a user in the system.
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString(of = {"userId", "username", "email", "role"})
@EqualsAndHashCode(of = "userId")
public class User {

    private Integer userId;
    @Setter @NonNull private String firstName;
    @Setter @NonNull private String lastName;
    @Setter @NonNull private String username;
    @Setter @NonNull private String email;
    @NonNull private String passwordHash;
    @Setter @NonNull private Role role;
    private LocalDateTime startDate;
    @Setter private LocalDateTime lastLogin;
    @Setter private boolean isActive;

    public User(@NonNull String firstName, @NonNull String lastName, @NonNull String username,
                @NonNull String email, @NonNull String passwordHash, @NonNull Role role) {
        this(null, firstName, lastName, username, email, passwordHash, role, LocalDateTime.now(), null, true);
    }

    public void setPasswordHash(@NonNull String passwordHash) {
        this.passwordHash = passwordHash;
    }
}
