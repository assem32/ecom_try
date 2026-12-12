package com.ecom.ecom.service;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.ecom.ecom.exceptions.ApiException;
import com.ecom.ecom.exceptions.ResourceNotFoundException;
import com.ecom.ecom.model.Category;
import com.ecom.ecom.payload.CategoryDto;
import com.ecom.ecom.payload.CategoryResponse;
import com.ecom.ecom.repository.CategoryRepository;

@Service 
public class CategoryServiceImpl implements CategoryService{

    @Autowired 
    private CategoryRepository categoryRepository;

    @Autowired
    private ModelMapper modelMapper;


    private Long nextCategoryId = 1L;

    
    @Override
    public CategoryResponse getAllCategories(Integer pageNumber, Integer pageSize) {

        Pageable pageDetails = PageRequest.of(pageNumber,pageSize);
        Page<Category> categoryPage = categoryRepository.findAll(pageDetails);
        List<Category> allCategories = categoryPage.getContent();
        if(allCategories.size() == 0){
            throw new ApiException("No existing category");
        }

        List<CategoryDto> categoryDtos = allCategories.stream().map(
            category -> modelMapper.map(category, CategoryDto.class)
        ).toList();

        CategoryResponse categoryResponse= new CategoryResponse();
        categoryResponse.setCategories(categoryDtos);
        categoryResponse.setPageNumber(categoryPage.getNumber());
        categoryResponse.setPageSize(categoryPage.getSize());
        categoryResponse.setTotalElements(categoryPage.getTotalElements());
        categoryResponse.setTotalPages(categoryPage.getTotalPages());
        categoryResponse.setIsLastPage(categoryPage.isLast());
        return categoryResponse;
    }

    @Override
    public CategoryDto addCategory(CategoryDto categoryDto) {
        Category category = modelMapper.map(categoryDto, Category.class);
        Category category1 = categoryRepository.findByCategoryName(category.getCategoryName());

        if(category1 != null){
            throw new ApiException("Category with name " +categoryDto.getCategoryName()+" is found");
        }
        Category savedCategory =categoryRepository.save(category);
        CategoryDto categoryDto2 = modelMapper.map(savedCategory, CategoryDto.class);
        return categoryDto2;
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
    public CategoryDto updateCategory(Long categoryId, CategoryDto category) {
        Optional<Category> categoryOptional = categoryRepository.findById(categoryId);

        Category categorySaved = categoryOptional.orElseThrow(
        ()-> new ResourceNotFoundException(
            "Category",
            "category id",
            categoryId
        )
        );

        Category categoryToUpdate = modelMapper.map(category, Category.class);
       categoryToUpdate.setCategoryId(categoryId);
       categorySaved = categoryRepository.save(categoryToUpdate);
       return modelMapper.map(categorySaved, CategoryDto.class);

    }
    
}
