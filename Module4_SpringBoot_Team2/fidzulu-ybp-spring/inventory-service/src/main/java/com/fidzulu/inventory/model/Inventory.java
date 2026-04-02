package com.fidzulu.inventory.model;

import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Domain class tracking stock levels and warehouse location for a product.
 * Maps to the inventories table.
 * References products by ID only (cross-service boundary).
 */
@Getter
@NoArgsConstructor
public class Inventory {

    private Long productId;

    private int stockQuantity;

    private String warehouseLocation;

    public Inventory(Long productId, int stockQuantity, String warehouseLocation) {
        this.productId = productId;
        this.warehouseLocation = warehouseLocation;
        setStockQuantity(stockQuantity);
    }

    public void setStockQuantity(int stockQuantity) {
        if (stockQuantity < 0) {
            throw new IllegalArgumentException("stockQuantity must be >= 0");
        }
        this.stockQuantity = stockQuantity;
    }
}
