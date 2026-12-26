package com.payflow.product.service.impl;

import com.payflow.product.dto.CategoryRequest;
import com.payflow.product.dto.CategoryResponse;
import com.payflow.product.entity.ProductCategory;
import com.payflow.product.repository.ProductCategoryRepository;
import com.payflow.product.service.ProductCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductCategoryServiceImpl
        implements ProductCategoryService {

    private final ProductCategoryRepository categoryRepository;

    @Override
    @Transactional
    public CategoryResponse createCategory(CategoryRequest request) {

        String name = request.name().trim();

        if (categoryRepository.existsByNameIgnoreCase(name)) {
            throw new IllegalStateException("Category already exists");
        }

        ProductCategory category = new ProductCategory();
        category.setName(name);
        category.setDescription(request.description());

        ProductCategory savedCategory = categoryRepository.save(category);

        return new CategoryResponse(
                savedCategory.getId(),
                savedCategory.getName(),
                savedCategory.getDescription()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(category -> new CategoryResponse(
                        category.getId(),
                        category.getName(),
                        category.getDescription()
                ))
                .toList();
    }
}