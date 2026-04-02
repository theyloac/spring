package com.fidzulu.common.enums;

/**
 * Represents the type of event in a user session or activity log.
 */
public enum EventType {
    LOGIN("Login"),
    VIEW("View"),
    UPDATE("Update"),
    LOGOUT("Logout"),
    DOWNLOAD("Download"),
    REFRESHED("Refreshed");

    private final String displayName;

    EventType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
