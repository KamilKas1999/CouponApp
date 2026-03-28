package com.kasprzak.kamil.CouponApp.cqrs.command;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.util.UUID;

@Builder
public record UseCouponCommand(
        @NotBlank String couponCode,
        @NotBlank String userId,
        @NotBlank String clientIp
) {}
