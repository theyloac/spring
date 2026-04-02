package com.fidzulu.pricing.model;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;

/**
 * Represents a currency identified by ISO 4217 three-letter code.
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString(of = {"currencyCode", "currencySymbol"})
@EqualsAndHashCode(of = "currencyCode")
public class Currency {

    @NonNull private String currencyCode;

    @Setter @NonNull private String currencySymbol;
}
