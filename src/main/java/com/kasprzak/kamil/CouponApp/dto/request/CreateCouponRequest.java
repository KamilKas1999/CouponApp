package com.kasprzak.kamil.CouponApp.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record CreateCouponRequest(
        @NotBlank(message = "Coupon code must not be blank")
        @Size(max = 50, message = "Coupon code must be at most 50 characters")
        String couponCode,

        @Positive(message = "Maximum uses must be positive")
        int maxUses,

        @NotBlank(message = "Country must not be blank")
        String country
) {}
