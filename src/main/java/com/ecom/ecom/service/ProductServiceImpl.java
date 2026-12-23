package com.ecom.ecom.service;


import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ecom.ecom.exceptions.ApiException;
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

    @Autowired
    private FileService fileService;

    @Value("${project.image.path}")
    private String path;

    @Override
    public ProductDto addProduct(ProductDto product, Long categoryId) {
    Category category = categoryRepository.findById(categoryId)
            .orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId", categoryId));

    double price = product.getProductPrice() != null ? product.getProductPrice() : 0.0;
    double discount = product.getDiscount() != null ? product.getDiscount() : 0.0;
    double specialPrice = price - ((discount * 0.01) * price);

    Product productEntity = new Product();
    productEntity.setProductName(product.getProductName());
    productEntity.setDescription(product.getProductDescription());
    productEntity.setImageUrl("default.png");
    productEntity.setQuantity(product.getProductQuantity());
    productEntity.setPrice(price);
    productEntity.setDiscount(discount);
    productEntity.setSpecialPrice(specialPrice);
    productEntity.setCategory(category);

    Product savedProduct = productRepository.save(productEntity);

    return new ProductDto(
            savedProduct.getProductId(),
            savedProduct.getProductName(),
            savedProduct.getDescription(),
            savedProduct.getImageUrl(),
            savedProduct.getQuantity(),
            savedProduct.getPrice(),
            savedProduct.getDiscount(),
            savedProduct.getSpecialPrice()
    );
}

    @Override
    public ProductResponse getAllProduct(Integer pageNumber, Integer pageSize,String sortBy, String sortOrder) {
        Sort sortAndOrder = sortOrder.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending():Sort.by(sortBy).descending();
        Pageable pageDetails = PageRequest.of(pageNumber, pageSize,sortAndOrder);
        Page<Product> productPage = productRepository.findAll(pageDetails);
        List<Product> products = productPage.getContent(); 

        if(products.size() == 0){
            throw new ApiException("No existing Product"); 
        }

        // List<Product> products = productRepository.findAll();
        ProductResponse productResponse = new ProductResponse();
        List<ProductDto> productDtos = products.stream().map(
            product -> modelMapper.map(product, ProductDto.class)
        ).collect(Collectors.toList());
        productResponse.setProducts(productDtos);
        productResponse.setPageNumber(productPage.getNumber());
        productResponse.setPageSize(productPage.getSize());
        productResponse.setTotalElements(productPage.getTotalElements());
        productResponse.setTotalPages(productPage.getTotalPages());
        productResponse.setIsLastPage(productPage.isLast());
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

    @Override
    public ProductDto updateImage(Long productId, MultipartFile image) throws IOException {
        Product product = productRepository.findById(productId)
        .orElseThrow(()-> new ResourceNotFoundException("Product", "productId", productId));

        String fileName = fileService.updateImagePath(path, image);

        product.setImageUrl(fileName);

        Product productUpdated = productRepository.save(product);

        return modelMapper.map(productUpdated, ProductDto.class);
    }

}
