package com.ecom.ecom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ecom.ecom.model.Category;
import java.util.List;


public interface CategoryRepository extends JpaRepository<Category, Long> {
    public Category findByCategoryName(String categoryName);
}
