package com.fidzulu.product.business.service;

import com.fidzulu.product.model.Product;

import java.util.List;
import java.util.Optional;

/**
 * Template-method base that delegates CRUD operations to MyBatis repository.
 * Subtypes add domain-specific behaviour.
 *
 * @param <T> a Product type or subtype
 */
public abstract class AbstractProductDetailService<T extends Product>
        implements ProductDetailService<T> {

    @Override
    public Optional<T> findById(Long id) {
        // TODO: query MyBatis mapper for product by ID
        return Optional.empty();
    }

    @Override
    public List<T> findAll() {
        // TODO: query MyBatis mapper for all products
        return List.of();
    }

    @Override
    public T save(T entity) {
        // TODO: save product using MyBatis mapper
        return null;
    }

    @Override
    public void deleteById(Long id) {
        // TODO: delete product by ID using MyBatis mapper
    }
}
