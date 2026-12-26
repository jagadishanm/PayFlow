package com.payflow.product.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProductRequest(

        @NotNull(message = "Category ID is required")
        Long categoryId,

        @NotBlank(message = "Product name is required")
        @Size(max = 200, message = "Name cannot exceed 200 characters")
        String name,

        String description,

        @Size(max = 100, message = "Brand cannot exceed 100 characters")
        String brand

) {}