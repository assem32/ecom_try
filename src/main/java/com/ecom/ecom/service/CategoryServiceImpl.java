package com.ecom.ecom.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ecom.ecom.exceptions.ResourceNotFoundException;
import com.ecom.ecom.model.Category;
import com.ecom.ecom.repository.CategoryRepository;

@Service 
public class CategoryServiceImpl implements CategoryService{

    @Autowired 
    private CategoryRepository categoryRepository;


    private Long nextCategoryId = 1L;

    
    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public void addCategory(Category category) {
        categoryRepository.save(category);
    }

    @Override
    public String deleteCategory(Long categoryId) {
         Category categories = categoryRepository
         .findById(categoryId)
         .orElseThrow(
        ()-> new ResourceNotFoundException(
            "Category",
            "category id",
            categoryId
        )
        );


        categoryRepository.delete(categories);

        return  "Category Deleted";
    }

    @Override
    public Category updateCategory(Long categoryId, Category category) {
        Optional<Category> categoryOptional = categoryRepository.findById(categoryId);

        Category categorySaved = categoryOptional.orElseThrow(
        ()-> new ResourceNotFoundException(
            "Category",
            "category id",
            categoryId
        )
        );

       category.setCategoryId(categoryId);
       categorySaved = categoryRepository.save(category);
       return categorySaved;

    }
    
}
