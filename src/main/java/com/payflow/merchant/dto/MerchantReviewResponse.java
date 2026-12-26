
package com.payflow.merchant.dto;

import java.time.OffsetDateTime;

public record MerchantReviewResponse(

        Long merchantId,
        Long userId,
        String businessName,
        String approvalStatus,
        String rejectionReason,
        Long reviewedBy,
        OffsetDateTime reviewedAt,
        String message

) {}
