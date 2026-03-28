package com.kasprzak.kamil.CouponApp.cqrs.query;

import jakarta.validation.constraints.Min;

public record GetListCouponsQuery(
        @Min(0) int page,
        @Min(1) int size
) {}
