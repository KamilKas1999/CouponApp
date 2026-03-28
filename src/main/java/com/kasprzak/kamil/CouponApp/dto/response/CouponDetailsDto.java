package com.kasprzak.kamil.CouponApp.dto.response;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Builder
public record CouponDetailsDto(
        UUID id,
        String code,
        int maxUses,
        String countryCode,
        int currentUsage,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
