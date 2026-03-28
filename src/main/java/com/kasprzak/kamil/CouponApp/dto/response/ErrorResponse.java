package com.kasprzak.kamil.CouponApp.dto.response;

import java.time.Instant;

public record ErrorResponse(
        String error,
        String details,
        Instant timestamp
) {}
