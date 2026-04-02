package com.fidzulu.pricing.model;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * Represents an exchange rate between two currencies.
 * Exchange rates are directional: USD→EUR and EUR→USD are separate records.
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString(of = {"fromCurrencyCode", "toCurrencyCode", "rate"})
@EqualsAndHashCode(of = {"fromCurrencyCode", "toCurrencyCode"})
public class CurrencyRate {

    @NonNull private String fromCurrencyCode;
    @NonNull private String toCurrencyCode;
    @NonNull private BigDecimal rate;

    public BigDecimal convert(BigDecimal fromAmount) {
        if (fromAmount == null) {
            throw new IllegalArgumentException("Amount to convert cannot be null");
        }
        if (fromAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount to convert cannot be negative");
        }
        return fromAmount.multiply(this.rate);
    }
}
