package com.fidzulu.pricing.business.service;

import com.fidzulu.pricing.model.CurrencyRate;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

public class CurrencyRateServiceImpl implements CurrencyRateService {

    @Override
    public CurrencyRate findByFromAndToCurrency(String fromCurrencyCode, String toCurrencyCode) {
        return null;
    }

    @Override
    public List<CurrencyRate> findByFromCurrency(String fromCurrencyCode) {
        return Collections.emptyList();
    }

    @Override
    public List<CurrencyRate> findByToCurrency(String toCurrencyCode) {
        return Collections.emptyList();
    }

    @Override
    public CurrencyRate addCurrencyRate(CurrencyRate currencyRate) {
        return null;
    }

    @Override
    public void updateRate(CurrencyRate updatedCurrencyRate) {
        // TODO: validate and update
    }

    @Override
    public void deleteCurrencyRate(String fromCurrencyCode, String toCurrencyCode) {
        // TODO: delete from mapper
    }

    @Override
    public BigDecimal convertAmount(String fromCurrencyCode, String toCurrencyCode, BigDecimal fromAmount) {
        // TODO: lookup rate, delegate to CurrencyRate.convert()
        return null;
    }
}
