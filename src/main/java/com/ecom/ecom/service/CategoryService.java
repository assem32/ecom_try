package com.ecom.ecom.service;

import com.ecom.ecom.model.Category;
import com.ecom.ecom.payload.CategoryResponse;

public interface CategoryService {
    CategoryResponse getAllCategories();

    void addCategory(Category category);

    String deleteCategory(Long categoryId);

    Category updateCategory(Long categoryId, Category category);
}
