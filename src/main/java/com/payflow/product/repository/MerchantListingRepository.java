package com.payflow.product.repository;

import com.payflow.product.entity.MerchantListing;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MerchantListingRepository
        extends JpaRepository<MerchantListing, Long> {

    boolean existsByMerchantIdAndVariantId(
            Long merchantId, Long variantId
    );

    Optional<MerchantListing> findByIdAndMerchantId(
            Long id, Long merchantId
    );

    List<MerchantListing> findByMerchantId(Long merchantId);

    List<MerchantListing> findByVariantIdAndActiveTrue(
            Long variantId
    );
}