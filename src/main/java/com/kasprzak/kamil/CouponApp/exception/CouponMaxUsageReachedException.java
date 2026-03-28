package com.kasprzak.kamil.CouponApp.exception;

public class CouponMaxUsageReachedException extends RuntimeException{
    public CouponMaxUsageReachedException(String code) {
        super("Coupon " + code + " reached max uses");
    }
}
