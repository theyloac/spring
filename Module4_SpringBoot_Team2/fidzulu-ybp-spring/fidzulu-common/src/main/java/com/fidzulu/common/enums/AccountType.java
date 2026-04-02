package com.fidzulu.common.enums;

/**
 * Represents the type of account in the system.
 */
public enum AccountType {
    BUSINESS(1, "business", "Business Account"),
    PERSONAL(2, "personal", "Personal Account");

    private final int code;
    private final String dbValue;
    private final String displayName;

    AccountType(int code, String dbValue, String displayName) {
        this.code = code;
        this.dbValue = dbValue;
        this.displayName = displayName;
    }

    public int getCode() { return code; }
    public String getDbValue() { return dbValue; }
    public String getDisplayName() { return displayName; }

    public static AccountType fromCode(int code) {
        for (AccountType t : values()) {
            if (t.code == code) return t;
        }
        throw new IllegalArgumentException("Unknown AccountType code: " + code);
    }
}
