package com.ecom.ecom.service;

import com.ecom.ecom.model.Product;
import com.ecom.ecom.payload.ProductDto;
import com.ecom.ecom.payload.ProductResponse;

public interface ProductService {

    ProductDto addProduct(ProductDto product, Long categoryId);

    ProductResponse getAllProduct();

    ProductResponse getCategoryProduct(Long categoryId);

    ProductResponse searchProduct(String keyword);

    ProductDto updateProduct(ProductDto productDto, Long productId);

    void deleteProduct(Long productId);
    
}
