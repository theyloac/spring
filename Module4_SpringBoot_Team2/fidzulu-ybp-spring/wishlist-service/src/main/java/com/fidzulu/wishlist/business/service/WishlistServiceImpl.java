package com.fidzulu.wishlist.business.service;

import com.fidzulu.wishlist.model.Wishlist;

import java.util.Collections;
import java.util.List;

public class WishlistServiceImpl implements WishlistService {

    @Override
    public Wishlist createWishlist(Integer accountId, String name) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override
    public Wishlist getWishlistById(Integer wishlistId) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override
    public List<Wishlist> getWishlistsByAccountId(Integer accountId) {
        return Collections.emptyList();
    }

    @Override
    public void renameWishlist(Integer wishlistId, String name) {
        // TODO: implement
    }

    @Override
    public void deleteWishlist(Integer wishlistId) {
        // TODO: implement
    }

    @Override
    public void addItem(Integer wishlistId, Long productId) {
        // TODO: implement
    }

    @Override
    public void removeItem(Integer wishlistId, Long productId) {
        // TODO: implement
    }
}
