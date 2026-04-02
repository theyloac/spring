package com.fidzulu.cart.business.service;

import com.fidzulu.cart.model.Cart;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

public class CartServiceImpl implements CartService {

    @Override
    public Cart createCart(Integer accountId) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override
    public Cart getCartById(Integer cartId) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override
    public List<Cart> getCartsByAccountId(Integer accountId) {
        return Collections.emptyList();
    }

    @Override
    public void addItem(Integer cartId, Long productId, int quantity) {
        // TODO: implement
    }

    @Override
    public void removeItem(Integer cartId, Long productId) {
        // TODO: implement
    }

    @Override
    public void updateItemQuantity(Integer cartId, Long productId, int quantity) {
        // TODO: implement
    }

    @Override
    public BigDecimal getSubtotal(Integer cartId) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override
    public void checkout(Integer cartId) {
        // TODO: implement
    }
}
