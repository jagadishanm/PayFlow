package com.payflow.product.service;

import com.payflow.product.dto.CategoryRequest;
import com.payflow.product.dto.CategoryResponse;

import java.util.List;

public interface ProductCategoryService {

    CategoryResponse createCategory(CategoryRequest request);

    List<CategoryResponse> getAllCategories();
}