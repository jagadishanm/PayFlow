package com.payflow.merchant.service.impl;

import com.payflow.merchant.dto.*;
import com.payflow.merchant.entity.Merchant;
import com.payflow.merchant.enums.MerchantApprovalStatus;
import com.payflow.merchant.repository.MerchantRepository;
import com.payflow.merchant.service.MerchantService;
import com.payflow.user.entity.Role;
import com.payflow.user.enums.RoleName;
import com.payflow.user.entity.User;
import com.payflow.user.repository.RoleRepository;
import com.payflow.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class MerchantServiceImpl implements MerchantService {

    private final MerchantRepository merchantRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public MerchantServiceImpl(
            MerchantRepository merchantRepository,
            UserRepository userRepository,
            RoleRepository roleRepository) {

        this.merchantRepository = merchantRepository;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    @Transactional
    public MerchantRegistrationResponse registerMerchant(
            String userEmail,
            MerchantRegistrationRequest request) {

        // 1. Find the authenticated user
        User user = userRepository.findByEmailIgnoreCase(userEmail)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        // 2. Check whether the user has already applied
        if (merchantRepository.existsByUserId(user.getId())) {
            throw new IllegalArgumentException(
                    "You have already submitted a merchant application");
        }

        // 3. Find the MERCHANT role
        Role merchantRole = roleRepository.findByName(RoleName.MERCHANT)
                .orElseThrow(() ->
                        new IllegalStateException("MERCHANT role not found"));

        // 4. Create the merchant application
        Merchant merchant = new Merchant();

        merchant.setUser(user);
        merchant.setBusinessName(request.businessName());
        merchant.setBusinessDescription(request.businessDescription());
        merchant.setBusinessEmail(request.businessEmail());
        merchant.setBusinessPhone(request.businessPhone());
        merchant.setBusinessAddress(request.businessAddress());

        merchant.setApprovalStatus(
                MerchantApprovalStatus.PENDING_APPROVAL
        );

        // 5. Retain CUSTOMER role and add MERCHANT role
        user.getRoles().add(merchantRole);

        // 6. Save the merchant application
        Merchant savedMerchant = merchantRepository.save(merchant);

        // 7. Return response
        return new MerchantRegistrationResponse(
                savedMerchant.getId(),
                user.getId(),
                savedMerchant.getBusinessName(),
                savedMerchant.getBusinessEmail(),
                savedMerchant.getApprovalStatus().name(),
                "Merchant application submitted successfully"
        );
    }


    @Override
    @Transactional
    public MerchantReviewResponse approveMerchant(Long merchantId, String adminEmail) {

        Merchant merchant = merchantRepository.findById(merchantId)
                .orElseThrow(() -> new IllegalArgumentException("Merchant application not found"));

        if (merchant.getApprovalStatus() != MerchantApprovalStatus.PENDING_APPROVAL) {
            throw new IllegalStateException("Only pending merchant applications can be approved");
        }

        User admin = userRepository.findByEmailIgnoreCase(adminEmail)
                .orElseThrow(() -> new IllegalArgumentException("Admin user not found"));

        merchant.setApprovalStatus(MerchantApprovalStatus.APPROVED);
        merchant.setRejectionReason(null);
        merchant.setReviewedBy(admin);
        merchant.setReviewedAt(OffsetDateTime.now());

        Merchant savedMerchant = merchantRepository.save(merchant);

        return new MerchantReviewResponse(
                savedMerchant.getId(),
                savedMerchant.getUser().getId(),
                savedMerchant.getBusinessName(),
                savedMerchant.getApprovalStatus().name(),
                savedMerchant.getRejectionReason(),
                admin.getId(),
                savedMerchant.getReviewedAt(),
                "Merchant approved successfully"
        );
    }

    @Override
    @Transactional
    public MerchantReviewResponse rejectMerchant(
            Long merchantId,
            String adminEmail,
            MerchantRejectionRequest request
    ) {

        Merchant merchant = merchantRepository.findById(merchantId)
                .orElseThrow(() -> new IllegalArgumentException("Merchant application not found"));

        if (merchant.getApprovalStatus() != MerchantApprovalStatus.PENDING_APPROVAL) {
            throw new IllegalStateException("Only pending merchant applications can be rejected");
        }

        User admin = userRepository.findByEmailIgnoreCase(adminEmail)
                .orElseThrow(() -> new IllegalArgumentException("Admin user not found"));

        merchant.setApprovalStatus(MerchantApprovalStatus.REJECTED);
        merchant.setRejectionReason(request.reason());
        merchant.setReviewedBy(admin);
        merchant.setReviewedAt(OffsetDateTime.now());

        Merchant savedMerchant = merchantRepository.save(merchant);

        return new MerchantReviewResponse(
                savedMerchant.getId(),
                savedMerchant.getUser().getId(),
                savedMerchant.getBusinessName(),
                savedMerchant.getApprovalStatus().name(),
                savedMerchant.getRejectionReason(),
                admin.getId(),
                savedMerchant.getReviewedAt(),
                "Merchant rejected successfully"
        );
    }


    @Override
    @Transactional(readOnly = true)
    public List<MerchantApplicationResponse> getPendingApplications() {

        return merchantRepository
                .findByApprovalStatus(MerchantApprovalStatus.PENDING_APPROVAL)
                .stream()
                .map(merchant -> new MerchantApplicationResponse(
                        merchant.getId(),
                        merchant.getUser().getId(),
                        merchant.getBusinessName(),
                        merchant.getBusinessEmail(),
                        merchant.getBusinessPhone(),
                        merchant.getBusinessAddress(),
                        merchant.getBusinessDescription(),
                        merchant.getApprovalStatus().name(),
                        merchant.getCreatedAt()
                ))
                .toList();
    }


}
