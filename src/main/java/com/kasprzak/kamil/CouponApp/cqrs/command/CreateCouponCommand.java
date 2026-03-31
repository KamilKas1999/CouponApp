package com.kasprzak.kamil.CouponApp.cqrs.command;
import lombok.Builder;

@Builder
public record CreateCouponCommand(
        String couponCode,
        Integer maxUses,
        String countryCode
) {}
