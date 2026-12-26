package com.payflow.product.repository;

import com.payflow.product.entity.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductCategoryRepository
        extends JpaRepository<ProductCategory, Long> {

    boolean existsByNameIgnoreCase(String name);
}