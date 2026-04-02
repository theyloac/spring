package com.fidzulu.product.business.service;

import com.fidzulu.product.model.Brand;

import java.util.List;
import java.util.Optional;

/**
 * Service contract for Brand operations.
 */
public interface BrandService {

    Brand createBrand(String name);

    Optional<Brand> getBrandById(Long id);

    Optional<Brand> getBrandByName(String name);

    List<Brand> getAllBrands();

    Brand updateBrand(Brand brand);

    void deleteBrand(Long id);
}
