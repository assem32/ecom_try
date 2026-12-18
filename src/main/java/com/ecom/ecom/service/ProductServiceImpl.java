package com.ecom.ecom.service;


import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecom.ecom.exceptions.ResourceNotFoundException;
import com.ecom.ecom.model.Category;
import com.ecom.ecom.model.Product;
import com.ecom.ecom.payload.ProductDto;
import com.ecom.ecom.repository.CategoryRepository;
import com.ecom.ecom.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public ProductDto addProduct(Product product, Long categoryId) {
        Category category = categoryRepository.findById(
            categoryId
        ).orElseThrow( () ->
         new ResourceNotFoundException("Category " , "categoryId", categoryId)
        );

        product.setCategory(category);

        double specialPrice = product.getPrice() - ((product.getDiscount() * 0.01) * product.getPrice());

        product.setImageUrl("default.png");

        Product savedProduct = productRepository.save(product);

        
        return modelMapper.map(savedProduct,ProductDto.class);
    }
    
}
