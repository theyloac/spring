package com.fidzulu.wishlist.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.ToString;

import java.time.LocalDateTime;

/**
 * Single product entry in a Wishlist.
 * References products by ID only (cross-service boundary).
 */
@Getter
@ToString(of = {"wishlist", "productId"})
@EqualsAndHashCode(of = {"wishlist", "productId"})
@NoArgsConstructor
public class WishlistItem {

    private Wishlist wishlist;
    private Long productId;
    private LocalDateTime addedAt;

    public WishlistItem(@NonNull Wishlist wishlist, @NonNull Long productId) {
        this.wishlist = wishlist;
        this.productId = productId;
        this.addedAt = LocalDateTime.now();
    }

    public WishlistItem(@NonNull Wishlist wishlist, @NonNull Long productId,
                        @NonNull LocalDateTime addedAt) {
        this.wishlist = wishlist;
        this.productId = productId;
        this.addedAt = addedAt;
    }
}
