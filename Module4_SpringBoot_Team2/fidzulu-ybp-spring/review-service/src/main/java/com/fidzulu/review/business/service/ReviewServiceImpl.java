package com.fidzulu.review.business.service;

import com.fidzulu.review.model.Review;

import java.math.BigDecimal;
import java.util.List;

/**
 * Stub implementation — all methods throw UnsupportedOperationException.
 * This service is a placeholder for future implementation.
 */
public class ReviewServiceImpl implements ReviewService {

    @Override
    public Review createReview(Long productId, Integer userId, BigDecimal rating, String comment) {
        throw new UnsupportedOperationException("ReviewService is not yet implemented");
    }

    @Override
    public Review getReviewById(Integer revId) {
        throw new UnsupportedOperationException("ReviewService is not yet implemented");
    }

    @Override
    public List<Review> getReviewsByProductId(Long productId) {
        throw new UnsupportedOperationException("ReviewService is not yet implemented");
    }

    @Override
    public List<Review> getReviewsByUserId(Integer userId) {
        throw new UnsupportedOperationException("ReviewService is not yet implemented");
    }

    @Override
    public void deleteReview(Integer revId) {
        throw new UnsupportedOperationException("ReviewService is not yet implemented");
    }
}
