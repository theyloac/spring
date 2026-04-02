package com.fidzulu.product.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Maps to the products_details table (1-to-1 with Product).
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ProductDetail {

    private String description;
    private String brand;
    private String countryOfOrigin;
    private String warrantyInfo;
    private BigDecimal weight;
    private String dimensions;
    private LocalDateTime releaseDate;
}
