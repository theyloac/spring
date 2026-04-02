package com.fidzulu.product.business.service;

import com.fidzulu.product.model.Product;

import java.util.List;
import java.util.Optional;

/**
 * Generic service contract for product-detail operations.
 *
 * @param <T> a Product type or subtype
 */
public interface ProductDetailService<T extends Product> {

    Optional<T> findById(Long id);

    List<T> findAll();

    T save(T entity);

    void deleteById(Long id);
}
