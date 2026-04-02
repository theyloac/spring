package com.fidzulu.pricing.model;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * Represents a tax rate for a specific category and region combination.
 * References categories and regions by ID only (cross-service boundary).
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString(of = {"categoryId", "regionId", "taxRate"})
@EqualsAndHashCode(of = {"categoryId", "regionId"})
public class Tax {

    @NonNull private Long categoryId;
    @NonNull private Integer regionId;
    @NonNull private BigDecimal taxRate;
}
