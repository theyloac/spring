package com.fidzulu.product.business.service;

import com.fidzulu.product.model.Category;

import java.util.List;
import java.util.Optional;

/**
 * Placeholder implementation of {@link CategoryService}.
 */
public class CategoryServiceImpl implements CategoryService {

    @Override
    public Category createCategory(String name, String description, Category parent) {
        // TODO: create and persist using MyBatis mapper
        return null;
    }

    @Override
    public Optional<Category> getCategoryById(Long id) {
        return Optional.empty();
    }

    @Override
    public Optional<Category> getCategoryByName(String name) {
        return Optional.empty();
    }

    @Override
    public List<Category> getAllCategories() {
        return List.of();
    }

    @Override
    public List<Category> getTopLevelCategories() {
        return List.of();
    }

    @Override
    public List<Category> getChildCategories(Category parent) {
        return List.of();
    }

    @Override
    public Category updateCategory(Category category) {
        return null;
    }

    @Override
    public void deleteCategory(Long id) {
        // TODO: delete using MyBatis mapper
    }
}
