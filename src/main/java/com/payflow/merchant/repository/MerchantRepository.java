package com.payflow.merchant.repository;

import com.payflow.merchant.entity.Merchant;
import com.payflow.merchant.enums.MerchantApprovalStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MerchantRepository extends JpaRepository<Merchant, Long> {

    Optional<Merchant> findByUserId(Long userId);

    boolean existsByUserId(Long userId);

    List<Merchant> findByApprovalStatus(MerchantApprovalStatus approvalStatus);
}
