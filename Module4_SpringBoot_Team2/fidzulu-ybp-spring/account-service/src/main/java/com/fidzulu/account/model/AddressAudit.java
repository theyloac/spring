package com.fidzulu.account.model;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.ToString;

import java.time.LocalDateTime;

/**
 * Audit record capturing before/after values for address modifications.
 * References changedBy as a userId (Integer) instead of User object (cross-service boundary).
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString(of = {"auditID", "operation", "changedOn"})
@EqualsAndHashCode(of = "auditID")
public class AddressAudit {

    private Integer auditID;
    @NonNull private Address address;
    @NonNull private Account account;
    @NonNull private String operation;
    private String oldStreet;
    private String oldCity;
    private String oldPostalCode;
    private String newStreet;
    private String newCity;
    private String newPostalCode;
    @NonNull private Integer changedByUserId;
    @NonNull private LocalDateTime changedOn;

    public AddressAudit(@NonNull Address address, @NonNull Account account, @NonNull String operation,
                        String oldStreet, String oldCity, String oldPostalCode,
                        String newStreet, String newCity, String newPostalCode,
                        @NonNull Integer changedByUserId) {
        this(null, address, account, operation, oldStreet, oldCity, oldPostalCode,
             newStreet, newCity, newPostalCode, changedByUserId, LocalDateTime.now());
    }
}
