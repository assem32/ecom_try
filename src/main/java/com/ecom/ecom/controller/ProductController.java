package com.ecom.ecom.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ecom.ecom.config.AppConstants;
import com.ecom.ecom.payload.ProductDto;
import com.ecom.ecom.payload.ProductResponse;
import com.ecom.ecom.service.ProductService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api")
public class ProductController {

    @Autowired
    private ProductService productService;
    
    @PostMapping("/admin/category/{categoryId}/product")
    public ResponseEntity<ProductDto> addProduct(
        @RequestBody ProductDto product,
        @PathVariable Long categoryId) {
            ProductDto productDto = productService.addProduct(product, categoryId);
        return new ResponseEntity<>(productDto,HttpStatus.CREATED);
    }

    @GetMapping("/public/product")
    public ResponseEntity<ProductResponse> getAllProduct(
        @RequestParam(name= "pageNumber",
        defaultValue = AppConstants.PAGE_NUMBER,
        required = false) Integer pageNumber,
        @RequestParam(name= "pageSize",
        defaultValue = AppConstants.PAGE_SIZE,
        required = false) Integer pageSize,
        @RequestParam(name= "sortBy", defaultValue = AppConstants.SORT_BY_PRODUCT, required = false) String sortBy,
        @RequestParam(name= "sortOrder", defaultValue = AppConstants.SORT_ORDER, required = false) String sortOrder
    ) {
        ProductResponse productResponse = productService.getAllProduct(pageNumber, pageSize, sortBy, sortOrder);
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
    public ResponseEntity<ProductDto> updateProduct(@RequestBody ProductDto productDto, @PathVariable Long productId) {
        ProductDto updatedProductDto = productService.updateProduct(productDto, productId);
        
        return new ResponseEntity<>(updatedProductDto, HttpStatus.OK);
    }

    @DeleteMapping("/admin/product/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long productId) {
        productService.deleteProduct(productId);
        return new ResponseEntity<>("Product deleted successfully", HttpStatus.OK);
    }

    @PutMapping("/admin/product/{productId}")
    public ResponseEntity<ProductDto> updateImage(@PathVariable Long productId,@RequestParam("image") MultipartFile image) throws IOException{
        ProductDto productDto = productService.updateImage(productId,image);
        return new ResponseEntity<>(productDto,HttpStatus.ACCEPTED);
    }

    
    
}
