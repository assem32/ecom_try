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
import com.ecom.ecom.payload.ProductResponse;
import com.ecom.ecom.service.ProductService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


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

    @GetMapping("/public/product")
    public ResponseEntity<ProductResponse> getAllProduct() {
        ProductResponse productResponse = productService.getAllProduct();
        return new ResponseEntity<>(productResponse,HttpStatus.OK);
    }
    
    @GetMapping("/public/category/{categoryId}/product")
    public ResponseEntity<ProductResponse> getCategoryProdut(@PathVariable Long categoryId) {
        ProductResponse productResponse = productService.getCategoryProduct(categoryId);
        return new ResponseEntity <>(productResponse,HttpStatus.OK);
    }

    @GetMapping("/public/product/{keyword}")
    public ResponseEntity<ProductResponse> searchProduct(@PathVariable String keyword) {
        ProductResponse productResponse = productService.searchProduct(keyword);
        return new ResponseEntity<>(productResponse,HttpStatus.OK);
    }
    
    @PostMapping("/admin/product/{productId}")
    public ProductDto updateProduct(@RequestBody ProductDto productDto, @PathVariable Long productId) {
        ProductDto updatedProductDto = productService.updateProduct(productDto, productId);
        
        return updatedProductDto;
    }

    @DeleteMapping("/admin/product/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long productId) {
        productService.deleteProduct(productId);
        return new ResponseEntity<>("Product deleted successfully", HttpStatus.OK);
    }
    
    
}
