package com.kasprzak.kamil.CouponApp.exception;

public class CouponAlreadyUsedByUserException extends RuntimeException {
    public CouponAlreadyUsedByUserException(String couponCode, String userId) {
        super("User with ID " + userId + " has already used coupon: " + couponCode);
    }
}
