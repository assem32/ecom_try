package com.ecom.ecom.service;

import com.ecom.ecom.model.Category;
import com.ecom.ecom.payload.CategoryDto;
import com.ecom.ecom.payload.CategoryResponse;

public interface CategoryService {
    CategoryResponse getAllCategories(Integer pageNumber, Integer pageSize);

    CategoryDto addCategory(CategoryDto categoryDto);

    String deleteCategory(Long categoryId);

    CategoryDto updateCategory(Long categoryId, CategoryDto category);
}
