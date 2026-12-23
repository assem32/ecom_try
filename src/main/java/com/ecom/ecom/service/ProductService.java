package com.ecom.ecom.service;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

import com.ecom.ecom.payload.ProductDto;
import com.ecom.ecom.payload.ProductResponse;

public interface ProductService {

    ProductDto addProduct(ProductDto product, Long categoryId);

    ProductResponse getAllProduct(Integer pageNumber, Integer pageSize,String sortBy, String sortOrder);

    ProductResponse getCategoryProduct(Long categoryId);

    ProductResponse searchProduct(String keyword);

    ProductDto updateProduct(ProductDto productDto, Long productId);

    void deleteProduct(Long productId);

    ProductDto updateImage(Long productId, MultipartFile image) throws IOException;
    
}
