package com.fidzulu.wishlist.business.service;

import com.fidzulu.wishlist.model.Wishlist;

import java.util.List;

public interface WishlistService {
    Wishlist createWishlist(Integer accountId, String name);
    Wishlist getWishlistById(Integer wishlistId);
    List<Wishlist> getWishlistsByAccountId(Integer accountId);
    void renameWishlist(Integer wishlistId, String name);
    void deleteWishlist(Integer wishlistId);
    void addItem(Integer wishlistId, Long productId);
    void removeItem(Integer wishlistId, Long productId);
}
