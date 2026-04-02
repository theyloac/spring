package com.fidzulu.product.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Domain class representing a product brand.
 * Maps to the brands table.
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Brand {

    private Long id;

    @Setter
    private String name;
}
