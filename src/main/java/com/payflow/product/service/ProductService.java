package com.payflow.product.service;

import com.payflow.product.dto.ProductRequest;
import com.payflow.product.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    ProductResponse createProduct(ProductRequest request, String email);

    ProductResponse suggestProduct(ProductRequest request, String email);

    List<ProductResponse> getActiveProducts();

    List<ProductResponse> getPendingProducts();

    ProductResponse approveProduct(Long productId, String email);

    ProductResponse rejectProduct(Long productId, String email);
}