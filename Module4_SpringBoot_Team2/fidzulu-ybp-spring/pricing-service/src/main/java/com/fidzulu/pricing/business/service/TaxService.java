package com.fidzulu.pricing.business.service;

import com.fidzulu.pricing.model.Tax;

import java.util.List;

/**
 * Service interface for tax rate operations.
 * References categories and regions by ID (cross-service boundary).
 */
public interface TaxService {
    Tax findByCategoryAndRegion(Long categoryId, Integer regionId);
    List<Tax> findByCategory(Long categoryId);
    List<Tax> findByRegion(Integer regionId);
    Tax addTax(Tax tax);
    void updateTaxRate(Tax updatedTax);
    void deleteTax(Long categoryId, Integer regionId);
}
