package com.ecom.ecom.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecom.ecom.model.Category;
import com.ecom.ecom.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategoryOrderByPrice(Category category);

    List<Product> findByProductNameLikeIgnoreCase(String keyword);

}
