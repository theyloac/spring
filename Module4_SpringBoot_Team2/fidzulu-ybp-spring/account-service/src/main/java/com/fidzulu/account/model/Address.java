package com.fidzulu.account.model;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;

/**
 * Represents an address in the system, associated with an account.
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString(of = {"addressID", "addressStreet", "addressCity", "region"})
@EqualsAndHashCode(of = "addressID")
public class Address {

    private Integer addressID;
    @NonNull private Account account;
    @Setter @NonNull private String addressStreet;
    @Setter @NonNull private String addressCity;
    @Setter @NonNull private Region region;
    @Setter @NonNull private String addressPostalCode;

    public Address(@NonNull Account account, @NonNull String street, @NonNull String city,
                   @NonNull Region region, @NonNull String postalCode) {
        this(null, account, street, city, region, postalCode);
    }

    public void setAddress(String street, String city, String postalCode, Region region) {
        this.addressStreet = street;
        this.addressCity = city;
        this.addressPostalCode = postalCode;
        this.region = region;
    }
}
