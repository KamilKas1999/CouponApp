package com.kasprzak.kamil.CouponApp.cqrs.query;

public record GetListCouponsQuery(
        int page,
        int size
) {}
