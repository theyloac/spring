package com.fidzulu.common.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

/**
 * Represents a region in the system.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Region {
    @NonNull private Integer regId;
    @NonNull private String regName;
}
