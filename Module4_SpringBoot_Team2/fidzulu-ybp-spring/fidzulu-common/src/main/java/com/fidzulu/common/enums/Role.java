package com.fidzulu.common.enums;

/**
 * Represents the role of a user in the system.
 */
public enum Role {
    ADMIN("Administrator"),
    CUSTOMER("Customer"),
    GUEST("Guest");

    private final String displayName;

    Role(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
