package com.fidzulu.pricing.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Represents a price for a product during a specific time period.
 * Prices are immutable records — they are never edited.
 * References products by ID only (cross-service boundary).
 */
@Getter
@ToString
@EqualsAndHashCode(of = {"productId", "startDate"})
@NoArgsConstructor
public class Price {

    private Long productId;
    private String currency;
    private BigDecimal basePrice;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    /** Use when creating a new active price. */
    public Price(@NonNull Long productId, @NonNull String currency,
                 @NonNull BigDecimal basePrice, @NonNull LocalDateTime startDate) {
        if (currency.length() != 3) {
            throw new IllegalArgumentException("Currency must be a 3-character ISO 4217 code");
        }
        if (basePrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Base price must be greater than zero");
        }
        this.productId = productId;
        this.currency = currency;
        this.basePrice = basePrice;
        this.startDate = startDate;
        this.endDate = null;
    }

    /** Use when loading an existing price from the database. */
    public Price(@NonNull Long productId, @NonNull String currency,
                 @NonNull BigDecimal basePrice, @NonNull LocalDateTime startDate, LocalDateTime endDate) {
        if (currency.length() != 3) {
            throw new IllegalArgumentException("Currency must be a 3-character ISO 4217 code");
        }
        if (basePrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Base price must be greater than zero");
        }
        this.productId = productId;
        this.currency = currency;
        this.basePrice = basePrice;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public void setEndDate(@NonNull LocalDateTime endDate) {
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date cannot be before start date");
        }
        this.endDate = endDate;
    }

    public boolean isActive() {
        return endDate == null || endDate.isAfter(LocalDateTime.now());
    }
}
