package com.fidzulu.product.business.service;

import com.fidzulu.product.model.Category;

import java.util.List;
import java.util.Optional;

/**
 * Service contract for Category operations.
 */
public interface CategoryService {

    Category createCategory(String name, String description, Category parent);

    Optional<Category> getCategoryById(Long id);

    Optional<Category> getCategoryByName(String name);

    List<Category> getAllCategories();

    List<Category> getTopLevelCategories();

    List<Category> getChildCategories(Category parent);

    Category updateCategory(Category category);

    void deleteCategory(Long id);
}
