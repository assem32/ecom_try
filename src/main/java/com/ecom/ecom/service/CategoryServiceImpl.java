package com.ecom.ecom.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ecom.ecom.model.Category;

@Service 
public class CategoryServiceImpl implements CategoryService{

    private List<Category> categories = new ArrayList<>();

    
    @Override
    public List<Category> getAllCategories() {
        return categories;
    }

    @Override
    public void addCategory(Category category) {
        categories.add(category);
    }
    
}
