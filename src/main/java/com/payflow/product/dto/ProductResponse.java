package com.payflow.product.dto;

import com.payflow.product.enums.ProductApprovalStatus;

public record ProductResponse(
        Long id,
        Long categoryId,
        String name,
        String description,
        String brand,
        ProductApprovalStatus approvalStatus,
        boolean active
) {}