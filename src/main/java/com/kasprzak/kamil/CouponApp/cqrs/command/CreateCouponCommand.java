package com.kasprzak.kamil.CouponApp.cqrs.command;
import lombok.Builder;

@Builder
public record CreateCouponCommand(
        String code,
        Integer maxUses,
        String countryCode
) {}
