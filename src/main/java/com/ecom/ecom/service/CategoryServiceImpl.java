package com.ecom.ecom.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.ecom.ecom.model.Category;

@Service 
public class CategoryServiceImpl implements CategoryService{

    private List<Category> categories = new ArrayList<>();

    private Long nextCategoryId = 1L;

    
    @Override
    public List<Category> getAllCategories() {
        return categories;
    }

    @Override
    public void addCategory(Category category) {
        category.setCategoryId(nextCategoryId++);
        categories.add(category);
    }

    @Override
    public String deleteCategory(Long categoryId) {
        Category categoryToDelete = categories
        .stream()
        .filter(
            c -> c.getCategoryId().equals(categoryId)
        ).findFirst().orElse(null);

        if(categoryToDelete == null){
            return "No Category found";
        }

        return  "Category Deleted";
    }

    @Override
    public Category updateCategory(Long categoryId, Category category) {
        Optional<Category> categoryOptional = categories
        .stream()
        .filter(
            c -> c.getCategoryId().equals(categoryId)
        ).findFirst();

        if(categoryOptional.isPresent()){
            Category existingCategory = categoryOptional.get();
            existingCategory.setCategoryName(category.getCategoryName());
            return existingCategory;
        }
        else{
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"no ");
        }

    }
    
}
