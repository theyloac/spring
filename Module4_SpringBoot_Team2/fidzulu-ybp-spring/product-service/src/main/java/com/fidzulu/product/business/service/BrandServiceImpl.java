package com.fidzulu.product.business.service;

import com.fidzulu.product.model.Brand;

import java.util.List;
import java.util.Optional;

/**
 * Placeholder implementation of {@link BrandService}.
 */
public class BrandServiceImpl implements BrandService {

    @Override
    public Brand createBrand(String name) {
        // TODO: create new Brand, save using MyBatis mapper, return it
        return null;
    }

    @Override
    public Optional<Brand> getBrandById(Long id) {
        // TODO: query MyBatis mapper for brand by ID
        return Optional.empty();
    }

    @Override
    public Optional<Brand> getBrandByName(String name) {
        // TODO: query MyBatis mapper for brand by name
        return Optional.empty();
    }

    @Override
    public List<Brand> getAllBrands() {
        // TODO: query MyBatis mapper for all brands
        return List.of();
    }

    @Override
    public Brand updateBrand(Brand brand) {
        // TODO: update brand using MyBatis mapper
        return null;
    }

    @Override
    public void deleteBrand(Long id) {
        // TODO: delete brand by ID using MyBatis mapper
    }
}
