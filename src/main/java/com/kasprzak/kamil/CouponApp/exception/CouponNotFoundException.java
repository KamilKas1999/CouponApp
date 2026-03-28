package com.kasprzak.kamil.CouponApp.exception;

public class CouponNotFoundException extends RuntimeException {
    public CouponNotFoundException(String code) {
        super("Coupon with code " + code + " not found");
    }
}
