package com.fidzulu.review.business.service;

import com.fidzulu.review.model.Review;

import java.math.BigDecimal;
import java.util.List;

/**
 * Service contract for product reviews.
 */
public interface ReviewService {
    Review createReview(Long productId, Integer userId, BigDecimal rating, String comment);
    Review getReviewById(Integer revId);
    List<Review> getReviewsByProductId(Long productId);
    List<Review> getReviewsByUserId(Integer userId);
    void deleteReview(Integer revId);
}
