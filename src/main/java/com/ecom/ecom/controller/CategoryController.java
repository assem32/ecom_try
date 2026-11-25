package com.ecom.ecom.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.ecom.model.Category;
import com.ecom.ecom.service.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping ("/api/public")
public class CategoryController {

    private CategoryService categoryService;

    

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/categories")
    public List<Category> getCategories() {
        return categoryService.getAllCategories();
    }

    @PostMapping ("/categories")
    public String addCategory(@Valid @RequestBody Category category) {
        categoryService.addCategory(category);
        return "Category added successfully";
    }

    @DeleteMapping ("/categories/{categoryId}")
    public String deleteCategory(@PathVariable Long categoryId){

        String status = categoryService.deleteCategory(categoryId);
        return status;
    }

    @PutMapping ("/categories/{categoryId}")
    public ResponseEntity<String> updateCategory(@PathVariable Long categoryId, @RequestBody Category category){
        try {
            categoryService.updateCategory(categoryId, category);
            return new ResponseEntity<>("Updated", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Category not found", HttpStatus.NOT_FOUND);
        }
    }
}
