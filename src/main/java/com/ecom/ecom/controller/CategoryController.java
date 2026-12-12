package com.ecom.ecom.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.ecom.config.AppConstants;
import com.ecom.ecom.payload.CategoryDto;
import com.ecom.ecom.payload.CategoryResponse;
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
    public CategoryResponse getCategories(
        @RequestParam(name= "pageNumber",
        defaultValue = AppConstants.PAGE_NUMBER,
        required = false) Integer pageNumber,
        @RequestParam(name= "pageSize",
        defaultValue = AppConstants.PAGE_SIZE,
        required = false) Integer pageSize,
        @RequestParam(name= "sortBy", defaultValue = AppConstants.SORT_BY, required = false) String sortBy,
        @RequestParam(name= "sortOrder", defaultValue = AppConstants.SORT_ORDER, required = false) String sortOrder
 ) {
        return categoryService.getAllCategories(pageNumber, pageSize,sortBy,sortOrder);
    }

    @PostMapping ("/categories")
    public ResponseEntity<CategoryDto> addCategory(@Valid @RequestBody CategoryDto category) {
        CategoryDto categoryDto = categoryService.addCategory(category);
        return new ResponseEntity<>(categoryDto,HttpStatus.CREATED);
    }

    @DeleteMapping ("/categories/{categoryId}")
    public String deleteCategory(@PathVariable Long categoryId){
        String status = categoryService.deleteCategory(categoryId);
        return status;
    }

    @PutMapping ("/categories/{categoryId}")
    public ResponseEntity<CategoryDto> updateCategory(@PathVariable Long categoryId, @RequestBody CategoryDto category){
            CategoryDto categoryDto= categoryService.updateCategory(categoryId, category);
            return new ResponseEntity<>(categoryDto, HttpStatus.OK);
    }
}
