package com.ecom.ecom.service;

import java.util.List;

import com.ecom.ecom.model.Category;

public interface CategoryService {
    List<Category> getAllCategories();

    void addCategory(Category category);

    String deleteCategory(Long categoryId);

    Category updateCategory(Long categoryId, Category category);
}
