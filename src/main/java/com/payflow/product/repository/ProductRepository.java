package com.payflow.product.repository;

import com.payflow.product.entity.Product;
import com.payflow.product.enums.ProductApprovalStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByApprovalStatusAndActiveTrue(
            ProductApprovalStatus approvalStatus
    );

    List<Product> findByApprovalStatus(
            ProductApprovalStatus approvalStatus
    );
}