package com.ecom.ecom.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.ecom.model.Category;

@RestController 
public class CategoryController {

    private List<Category> categories = new ArrayList<>();

    @GetMapping("/api/public/categories")
    public List<Category> getCategories() {
        return categories;
    }

    @PostMapping ("/api/public/categories")
    public String addCategory(@RequestBody Category category) {
        categories.add(category);
        return "Category added successfully";
    }
    
}
