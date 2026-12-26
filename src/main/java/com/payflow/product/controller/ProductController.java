package com.payflow.product.controller;

import com.payflow.product.dto.ProductRequest;
import com.payflow.product.dto.ProductResponse;
import com.payflow.product.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductResponse> createProduct(
            @Valid @RequestBody ProductRequest request,
            Authentication authentication) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productService.createProduct(
                        request,
                        authentication.getName()
                ));
    }

    @PostMapping("/suggestions")
    @PreAuthorize("hasRole('MERCHANT')")
    public ResponseEntity<ProductResponse> suggestProduct(
            @Valid @RequestBody ProductRequest request,
            Authentication authentication) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productService.suggestProduct(request, authentication.getName()));
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getActiveProducts() {

        return ResponseEntity.ok(productService.getActiveProducts());
    }

    @GetMapping("/pending")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ProductResponse>> getPendingProducts() {
        return ResponseEntity.ok(productService.getPendingProducts());
    }

    @PatchMapping("/{productId}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductResponse> approveProduct(
            @PathVariable Long productId,
            Authentication authentication) {

        return ResponseEntity.ok(
                productService.approveProduct(productId, authentication.getName())
        );
    }

    @PatchMapping("/{productId}/reject")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductResponse> rejectProduct(
            @PathVariable Long productId,
            Authentication authentication) {

        return ResponseEntity.ok(
                productService.rejectProduct(productId, authentication.getName())
        );
    }
}