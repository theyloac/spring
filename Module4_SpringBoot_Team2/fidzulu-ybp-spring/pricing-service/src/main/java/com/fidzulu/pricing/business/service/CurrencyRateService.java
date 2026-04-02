package com.fidzulu.pricing.business.service;

import com.fidzulu.pricing.model.CurrencyRate;

import java.math.BigDecimal;
import java.util.List;

public interface CurrencyRateService {
    CurrencyRate findByFromAndToCurrency(String fromCurrencyCode, String toCurrencyCode);
    List<CurrencyRate> findByFromCurrency(String fromCurrencyCode);
    List<CurrencyRate> findByToCurrency(String toCurrencyCode);
    CurrencyRate addCurrencyRate(CurrencyRate currencyRate);
    void updateRate(CurrencyRate updatedCurrencyRate);
    void deleteCurrencyRate(String fromCurrencyCode, String toCurrencyCode);
    BigDecimal convertAmount(String fromCurrencyCode, String toCurrencyCode, BigDecimal fromAmount);
}
