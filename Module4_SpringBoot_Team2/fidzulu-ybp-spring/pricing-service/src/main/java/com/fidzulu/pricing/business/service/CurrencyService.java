package com.fidzulu.pricing.business.service;

import com.fidzulu.pricing.model.Currency;

import java.util.List;

public interface CurrencyService {
    Currency findByCode(String currencyCode);
    List<Currency> findAll();
    Currency addCurrency(Currency currency);
    void updateCurrency(Currency updatedCurrency);
    void deleteCurrency(String currencyCode);
}
