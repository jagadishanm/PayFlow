package com.payflow.merchant.dto;

public record MerchantRegistrationResponse(

        Long merchantId,
        Long userId,
        String businessName,
        String businessEmail,
        String approvalStatus,
        String message

) {}
