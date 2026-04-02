package com.fidzulu.cart.business.service;

import com.fidzulu.cart.model.Cart;

import java.math.BigDecimal;
import java.util.List;

/**
 * Cart operations — all cross-service refs use IDs.
 */
public interface CartService {
    Cart createCart(Integer accountId);
    Cart getCartById(Integer cartId);
    List<Cart> getCartsByAccountId(Integer accountId);
    void addItem(Integer cartId, Long productId, int quantity);
    void removeItem(Integer cartId, Long productId);
    void updateItemQuantity(Integer cartId, Long productId, int quantity);
    BigDecimal getSubtotal(Integer cartId);
    void checkout(Integer cartId);
}
