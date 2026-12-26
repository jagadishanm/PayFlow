package com.payflow.product.serviceimpl;

import com.payflow.merchant.entity.Merchant;
import com.payflow.merchant.enums.MerchantApprovalStatus;
import com.payflow.merchant.repository.MerchantRepository;
import com.payflow.product.dto.ProductRequest;
import com.payflow.product.dto.ProductResponse;
import com.payflow.product.entity.Product;
import com.payflow.product.entity.ProductCategory;
import com.payflow.product.enums.ProductApprovalStatus;
import com.payflow.product.repository.ProductCategoryRepository;
import com.payflow.product.repository.ProductRepository;
import com.payflow.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.payflow.user.entity.User;
import com.payflow.user.repository.UserRepository;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final ProductCategoryRepository categoryRepository;
    private final MerchantRepository merchantRepository;

    @Override
    @Transactional
    public ProductResponse createProduct(ProductRequest request, String email) {
        Product product = buildProduct(request, email);
        product.setApprovalStatus(ProductApprovalStatus.APPROVED);
        product.setActive(true);

        return toResponse(productRepository.save(product));
    }

    @Override
    public ProductResponse suggestProduct(ProductRequest request, String email) {

        validateApprovedMerchant(email);

        Product product = buildProduct(request, email);

        product.setApprovalStatus(ProductApprovalStatus.PENDING_APPROVAL);
        product.setActive(true);

        return toResponse(productRepository.save(product));
    }

    @Override
    public List<ProductResponse> getPendingProducts() {
        return productRepository
                .findByApprovalStatus(ProductApprovalStatus.PENDING_APPROVAL)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public ProductResponse approveProduct(Long productId, String email) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));

        if (product.getApprovalStatus() != ProductApprovalStatus.PENDING_APPROVAL) {
            throw new IllegalStateException("Only pending products can be approved");
        }

        User admin = userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        product.setApprovalStatus(ProductApprovalStatus.APPROVED);
        product.setReviewedBy(admin.getId());
        product.setReviewedAt(Instant.now());

        return toResponse(productRepository.save(product));
    }

    @Override
    public ProductResponse rejectProduct(Long productId, String email) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));

        if (product.getApprovalStatus() != ProductApprovalStatus.PENDING_APPROVAL) {
            throw new IllegalStateException("Only pending products can be rejected");
        }

        User admin = userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        product.setApprovalStatus(ProductApprovalStatus.REJECTED);
        product.setReviewedBy(admin.getId());
        product.setReviewedAt(Instant.now());

        return toResponse(productRepository.save(product));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getActiveProducts() {
        return productRepository
                .findByApprovalStatusAndActiveTrue(ProductApprovalStatus.APPROVED)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private void validateApprovedMerchant(String email) {
        User user = userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Merchant merchant = merchantRepository.findByUserId(user.getId())
                .orElseThrow(() -> new IllegalArgumentException("Merchant not found"));

        if (merchant.getApprovalStatus() != MerchantApprovalStatus.APPROVED) {
            throw new IllegalStateException("Merchant is not approved");
        }
    }

    private Product buildProduct(ProductRequest request, String email) {

        ProductCategory category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));

        User user = userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Product product = new Product();
        product.setCategory(category);
        product.setName(request.name().trim());
        product.setDescription(request.description());
        product.setBrand(request.brand());
        product.setCreatedBy(user.getId());

        return product;
    }

    private ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getCategory().getId(),
                product.getName(),
                product.getDescription(),
                product.getBrand(),
                product.getApprovalStatus(),
                product.isActive()
        );
    }
}