package com.kasprzak.kamil.CouponApp.exception;

import java.util.UUID;

public class CouponAlreadyUsedByUserException extends RuntimeException {
    public CouponAlreadyUsedByUserException(String couponCode, UUID userId) {
        super("User with ID " + userId + " has already used coupon: " + couponCode);
    }
}
