
package com.payflow.merchant.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MerchantRegistrationRequest(

        @NotBlank(message = "Business name is required")
        @Size(max = 150, message = "Business name cannot exceed 150 characters")
        String businessName,

        @Size(max = 1000, message = "Description cannot exceed 1000 characters")
        String businessDescription,

        @NotBlank(message = "Business email is required")
        @Email(message = "Enter a valid business email")
        String businessEmail,

        @NotBlank(message = "Business phone is required")
        @Size(max = 20, message = "Phone number cannot exceed 20 characters")
        String businessPhone,

        @NotBlank(message = "Business address is required")
        @Size(max = 1000, message = "Address cannot exceed 1000 characters")
        String businessAddress

) {}
