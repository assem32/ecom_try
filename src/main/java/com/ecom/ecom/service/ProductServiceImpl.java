package com.ecom.ecom.service;


import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecom.ecom.exceptions.ResourceNotFoundException;
import com.ecom.ecom.model.Category;
import com.ecom.ecom.model.Product;
import com.ecom.ecom.payload.ProductDto;
import com.ecom.ecom.payload.ProductResponse;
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
    public ProductDto addProduct(ProductDto product, Long categoryId) {
        Category category = categoryRepository.findById(
            categoryId
        ).orElseThrow( () ->
         new ResourceNotFoundException("Category " , "categoryId", categoryId)
        );

        Product productEntity = modelMapper.map(product, Product.class);

        productEntity.setCategory(category);

        double specialPrice = productEntity.getPrice() - ((productEntity.getDiscount() * 0.01) * productEntity.getPrice());

        productEntity.setImageUrl("default.png");

        Product savedProduct = productRepository.save(productEntity);

        
        return modelMapper.map(savedProduct,ProductDto.class);
    }

    @Override
    public ProductResponse getAllProduct() {
        List<Product> products = productRepository.findAll();
        ProductResponse productResponse = new ProductResponse();
        List<ProductDto> productDtos = products.stream().map(
            product -> modelMapper.map(product, ProductDto.class)
        ).collect(Collectors.toList());
        productResponse.setProducts(productDtos);
        return productResponse;
    }

    @Override
    public ProductResponse getCategoryProduct(Long categoryId) {
        Category category = categoryRepository.findById(
            categoryId
        ).orElseThrow( () ->
         new ResourceNotFoundException("Category " , "categoryId", categoryId)
        );

        List<Product> products = productRepository.findByCategoryOrderByPrice(category);

        ProductResponse productResponse = new ProductResponse();
        List<ProductDto> productDtos = products.stream().map(
            product -> modelMapper.map(product, ProductDto.class)
        ).collect(Collectors.toList());
        productResponse.setProducts(productDtos);
        return productResponse;
    }

    @Override
    public ProductResponse searchProduct(String keyword) {
        List<Product> products = productRepository.findByProductNameLikeIgnoreCase('%' + keyword + '%');

        ProductResponse productResponse = new ProductResponse();
        List<ProductDto> productDtos = products.stream().map(
            product -> modelMapper.map(product, ProductDto.class)
        ).collect(Collectors.toList());
        productResponse.setProducts(productDtos);
        return productResponse;
    }

    @Override
    public ProductDto updateProduct(ProductDto productDto, Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));

        product.setProductName(productDto.getProductName());
        product.setDescription(productDto.getProductDescription());
        product.setPrice(productDto.getProductPrice());
        product.setSpecialPrice(productDto.getSpecialPrice());
        product.setDiscount(productDto.getDiscount());
        product.setQuantity(productDto.getProductQuantity());



        Product updatedProduct = productRepository.save(product);
        return modelMapper.map(updatedProduct, ProductDto.class);
    }

    @Override
    public void deleteProduct(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));

        productRepository.delete(product);
    }
    
}
