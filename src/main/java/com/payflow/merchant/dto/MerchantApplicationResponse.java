package com.payflow.merchant.dto;

import java.time.OffsetDateTime;

public record MerchantApplicationResponse(
        Long merchantId,
        Long userId,
        String businessName,
        String businessEmail,
        String businessPhone,
        String businessAddress,
        String businessDescription,
        String approvalStatus,
        OffsetDateTime createdAt
) {}
