package com.fidzulu.pricing.business.service;

import com.fidzulu.pricing.model.Price;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Defines the contract for all price-related business operations.
 * References products by ID (cross-service boundary).
 */
public interface PriceService {

    Price createPrice(Long productId, String currency, BigDecimal basePrice, LocalDateTime startDate);

    Price getCurrentPrice(Long productId);

    List<Price> getPriceHistory(Long productId);

    void deactivatePrice(Price price);
}
