package com.fidzulu.wishlist.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Named wishlist belonging to an account.
 * References accounts by ID only (cross-service boundary).
 */
@Getter
@ToString(of = {"wishlistId", "accountId", "name"})
@EqualsAndHashCode(of = "wishlistId")
@NoArgsConstructor
public class Wishlist {

    private Integer wishlistId;
    private Integer accountId;
    private String name;
    private LocalDateTime createdAt;
    private List<WishlistItem> items = new ArrayList<>();

    public Wishlist(@NonNull Integer accountId, @NonNull String name) {
        this.accountId = accountId;
        this.name = name;
        this.createdAt = LocalDateTime.now();
    }

    public Wishlist(@NonNull Integer wishlistId, @NonNull Integer accountId,
                    @NonNull String name, @NonNull LocalDateTime createdAt) {
        this.wishlistId = wishlistId;
        this.accountId = accountId;
        this.name = name;
        this.createdAt = createdAt;
    }

    public void setName(@NonNull String name) {
        if (name.trim().isEmpty()) {
            throw new IllegalArgumentException("Wishlist name cannot be empty");
        }
        this.name = name;
    }

    public void addItem(@NonNull WishlistItem item) {
        // TODO: implement
    }

    public void removeItem(@NonNull WishlistItem item) {
        // TODO: implement
    }
}
