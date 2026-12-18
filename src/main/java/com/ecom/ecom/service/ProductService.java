package com.ecom.ecom.service;

import com.ecom.ecom.model.Product;
import com.ecom.ecom.payload.ProductDto;

public interface ProductService {

    ProductDto addProduct(Product product, Long categoryId);
    
}
