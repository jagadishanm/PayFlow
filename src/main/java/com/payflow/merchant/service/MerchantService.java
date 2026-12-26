package com.payflow.merchant.service;

import com.payflow.merchant.dto.*;

import java.util.List;

public interface MerchantService {

    MerchantRegistrationResponse registerMerchant(
            String userEmail,
            MerchantRegistrationRequest request
    );

    MerchantReviewResponse approveMerchant(Long merchantId, String adminEmail);

    MerchantReviewResponse rejectMerchant(
            Long merchantId,
            String adminEmail,
            MerchantRejectionRequest request
    );

    List<MerchantApplicationResponse> getPendingApplications();
}
