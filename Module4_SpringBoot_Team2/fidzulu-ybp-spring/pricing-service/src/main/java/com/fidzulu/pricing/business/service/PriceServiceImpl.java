package com.fidzulu.pricing.business.service;

import com.fidzulu.pricing.model.Price;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

/**
 * Implements the PriceService interface.
 */
public class PriceServiceImpl implements PriceService {

    @Override
    public Price createPrice(Long productId, String currency,
                             BigDecimal basePrice, LocalDateTime startDate) {
        // TODO: close current active price, create new, persist
        throw new UnsupportedOperationException("createPrice is not yet implemented");
    }

    @Override
    public Price getCurrentPrice(Long productId) {
        // TODO: query for price where endDate is null
        throw new UnsupportedOperationException("getCurrentPrice is not yet implemented");
    }

    @Override
    public List<Price> getPriceHistory(Long productId) {
        // TODO: query for all prices by productId
        return Collections.emptyList();
    }

    @Override
    public void deactivatePrice(Price price) {
        // TODO: set endDate, persist
    }
}
