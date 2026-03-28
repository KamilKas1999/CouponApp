package com.kasprzak.kamil.CouponApp.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.UUID;

@Builder
public record UseCouponRequest(
        @NotNull(message = "Coupon code must not be blank")
        String couponCode,

        @NotBlank(message = "User ID must not be blank")
        String userId
) {}
