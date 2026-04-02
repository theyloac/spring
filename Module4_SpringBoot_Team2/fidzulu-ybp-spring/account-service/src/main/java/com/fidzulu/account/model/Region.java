package com.fidzulu.account.model;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;

/**
 * Represents a geographic region in the system.
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString(of = {"regionID", "regionName"})
@EqualsAndHashCode(of = "regionID")
public class Region {

    private Integer regionID;
    @Setter @NonNull private String regionName;

    public Region(@NonNull String regionName) {
        this(null, regionName);
    }

    public String getName() {
        return this.regionName;
    }

    public Integer getId() {
        return this.regionID;
    }
}
