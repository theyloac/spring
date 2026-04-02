package com.fidzulu.pricing.business.service;

import com.fidzulu.pricing.model.Currency;

import java.util.Collections;
import java.util.List;

public class CurrencyServiceImpl implements CurrencyService {

    @Override
    public Currency findByCode(String currencyCode) {
        // TODO: fetch from MyBatis mapper
        return null;
    }

    @Override
    public List<Currency> findAll() {
        return Collections.emptyList();
    }

    @Override
    public Currency addCurrency(Currency currency) {
        // TODO: validate and persist
        return null;
    }

    @Override
    public void updateCurrency(Currency updatedCurrency) {
        // TODO: validate and update
    }

    @Override
    public void deleteCurrency(String currencyCode) {
        // TODO: check referential integrity, delete
    }
}
