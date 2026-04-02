package com.fidzulu.cart.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NonNull;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Shopping cart belonging to an account.
 * References accounts by ID only (cross-service boundary).
 */
@Getter
@ToString(of = {"cartId", "accountId"})
@EqualsAndHashCode(of = "cartId")
public class Cart {

    private Integer cartId;
    private Integer accountId;
    private List<CartItem> items = new ArrayList<>();

    public Cart() {}

    public Cart(@NonNull Integer accountId) {
        this.accountId = accountId;
    }

    public Cart(Integer cartId, @NonNull Integer accountId) {
        this.cartId = cartId;
        this.accountId = accountId;
    }

    public void addItem(@NonNull CartItem item) {
        // TODO: implement
    }

    public void removeItem(@NonNull CartItem item) {
        // TODO: implement
    }

    public BigDecimal getSubtotal() {
        // TODO: implement
        return null;
    }
}
