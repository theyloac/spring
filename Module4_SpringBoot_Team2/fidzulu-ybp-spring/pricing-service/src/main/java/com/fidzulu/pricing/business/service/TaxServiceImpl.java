package com.fidzulu.pricing.business.service;

import com.fidzulu.pricing.model.Tax;

import java.util.Collections;
import java.util.List;

public class TaxServiceImpl implements TaxService {

    @Override
    public Tax findByCategoryAndRegion(Long categoryId, Integer regionId) {
        return null;
    }

    @Override
    public List<Tax> findByCategory(Long categoryId) {
        return Collections.emptyList();
    }

    @Override
    public List<Tax> findByRegion(Integer regionId) {
        return Collections.emptyList();
    }

    @Override
    public Tax addTax(Tax tax) {
        return null;
    }

    @Override
    public void updateTaxRate(Tax updatedTax) {
        // TODO: validate and update
    }

    @Override
    public void deleteTax(Long categoryId, Integer regionId) {
        // TODO: check integrity, delete
    }
}
