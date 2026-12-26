package com.payflow.product.repository;

import com.payflow.product.entity.ProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductVariantRepository
        extends JpaRepository<ProductVariant, Long> {

    boolean existsBySku(String sku);

    List<ProductVariant> findByProductId(Long productId);
}