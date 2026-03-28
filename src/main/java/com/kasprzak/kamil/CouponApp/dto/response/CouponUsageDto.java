package com.kasprzak.kamil.CouponApp.dto.response;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record CouponUsageDto(
        UUID id,
        String userId,
        LocalDateTime usedAt
) {}
