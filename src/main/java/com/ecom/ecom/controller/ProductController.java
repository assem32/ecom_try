package com.ecom.ecom.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecom.ecom.model.Product;
import com.ecom.ecom.payload.ProductDto;
import com.ecom.ecom.service.ProductService;

@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService productService;
    
    @PostMapping("/admin/category/{categoryId}/product")
    public ResponseEntity<ProductDto> addProduct(
        @RequestBody Product product,
        @PathVariable Long categoryId) {
            ProductDto productDto = productService.addProduct(product, categoryId);
        return new ResponseEntity<>(productDto,HttpStatus.CREATED);
    }
}
