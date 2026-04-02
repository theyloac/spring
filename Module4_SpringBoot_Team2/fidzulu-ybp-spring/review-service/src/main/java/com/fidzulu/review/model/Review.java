package com.fidzulu.review.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Product review written by a user.
 * References products and users by ID only (cross-service boundary).
 */
@Getter
@ToString(of = {"revId", "productId", "userId", "rating"})
@EqualsAndHashCode(of = "revId")
@NoArgsConstructor
public class Review {

    private Integer revId;
    private Long productId;
    private Integer userId;
    private BigDecimal rating;
    private String comment;
    private LocalDateTime createdAt;

    public Review(@NonNull Long productId, @NonNull Integer userId, BigDecimal rating, String comment) {
        this.productId = productId;
        this.userId = userId;
        setRating(rating);
        setComment(comment);
        this.createdAt = LocalDateTime.now();
    }

    public Review(Integer revId, @NonNull Long productId, @NonNull Integer userId,
                  BigDecimal rating, String comment, LocalDateTime createdAt) {
        this.revId = revId;
        this.productId = productId;
        this.userId = userId;
        setRating(rating);
        setComment(comment);
        this.createdAt = createdAt;
    }

    public void setRating(@NonNull BigDecimal rating) {
        if (rating.compareTo(BigDecimal.ZERO) < 0 || rating.compareTo(new BigDecimal("5.0")) > 0) {
            throw new IllegalArgumentException("Rating must be between 0.0 and 5.0");
        }
        this.rating = rating;
    }

    public void setComment(@NonNull String comment) {
        if (comment.trim().isEmpty()) {
            throw new IllegalArgumentException("Comment cannot be null or empty");
        }
        this.comment = comment;
    }
}
