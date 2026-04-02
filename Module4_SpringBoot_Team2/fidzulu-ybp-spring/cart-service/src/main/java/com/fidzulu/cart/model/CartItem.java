package com.fidzulu.cart.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * Single product entry inside a Cart.
 * References products by ID only (cross-service boundary).
 */
@Getter
@ToString(of = {"productId", "quantity"})
@EqualsAndHashCode(of = {"cart", "productId"})
@NoArgsConstructor
public class CartItem {

    private Cart cart;
    private Long productId;
    private int quantity;

    public CartItem(@NonNull Cart cart, @NonNull Long productId, int quantity) {
        this.cart = cart;
        this.productId = productId;
        setQuantity(quantity);
    }

    public void setQuantity(int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        this.quantity = quantity;
    }

    public BigDecimal getSubtotal() {
        // TODO: implement via pricing-service REST call
        return null;
    }
}
