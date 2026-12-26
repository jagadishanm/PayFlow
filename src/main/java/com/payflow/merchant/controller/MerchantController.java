package com.payflow.merchant.controller;

import com.payflow.merchant.dto.MerchantRegistrationRequest;
import com.payflow.merchant.dto.MerchantRegistrationResponse;
import com.payflow.merchant.service.MerchantService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchants")
public class MerchantController {

    private final MerchantService merchantService;

    public MerchantController(MerchantService merchantService) {
        this.merchantService = merchantService;
    }

    @PostMapping("/register")
    public ResponseEntity<MerchantRegistrationResponse> registerMerchant(
            @Valid @RequestBody MerchantRegistrationRequest request,
            Authentication authentication) {

        String userEmail = authentication.getName();

        MerchantRegistrationResponse response =
                merchantService.registerMerchant(userEmail, request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
