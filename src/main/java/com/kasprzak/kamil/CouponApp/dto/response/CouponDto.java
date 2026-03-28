package com.kasprzak.kamil.CouponApp.dto.response;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record CouponDto(
        UUID id,
        String code,
        int maxUses,
        String countryCode,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
