package com.fidzulu.product.model;

import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Base domain class mapping to the products table + products_details (via
 * composition). Also references Brand and Category per the OOAD domain design.
 */
@Getter
@NoArgsConstructor
public class Product {

    private Long id;
    private String name;
    private LocalDateTime createdAt;
    private ProductDetail detail;
    private Category category;
    private Brand brand;

    /** Backward-compatible constructor for product-detail subtypes. */
    public Product(Long id, String name, LocalDateTime createdAt, ProductDetail detail) {
        this.id = id;
        this.name = name;
        this.createdAt = createdAt;
        this.detail = detail;
    }

    /** Full constructor including catalog associations. */
    public Product(Long id, String name, LocalDateTime createdAt, ProductDetail detail,
                   Category category, Brand brand) {
        this(id, name, createdAt, detail);
        this.category = category;
        this.brand = brand;
    }
}
