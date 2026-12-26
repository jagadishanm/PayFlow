package com.payflow.merchant.controller;

import com.payflow.merchant.dto.MerchantApplicationResponse;
import com.payflow.merchant.dto.MerchantRejectionRequest;
import com.payflow.merchant.dto.MerchantReviewResponse;
import com.payflow.merchant.service.MerchantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/merchants")
@RequiredArgsConstructor
public class AdminMerchantController {

    private final MerchantService merchantService;

    @PostMapping("/{merchantId}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MerchantReviewResponse> approveMerchant(
            @PathVariable Long merchantId,
            Authentication authentication
    ) {
        MerchantReviewResponse response = merchantService.approveMerchant(
                merchantId,
                authentication.getName()
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/{merchantId}/reject")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MerchantReviewResponse> rejectMerchant(
            @PathVariable Long merchantId,
            @Valid @RequestBody MerchantRejectionRequest request,
            Authentication authentication
    ) {
        MerchantReviewResponse response = merchantService.rejectMerchant(
                merchantId,
                authentication.getName(),
                request
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/pending")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<MerchantApplicationResponse>> getPendingApplications() {

        List<MerchantApplicationResponse> applications =
                merchantService.getPendingApplications();

        return ResponseEntity.ok(applications);
    }
}
