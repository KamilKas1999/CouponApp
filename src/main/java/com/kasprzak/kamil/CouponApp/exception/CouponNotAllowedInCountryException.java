package com.kasprzak.kamil.CouponApp.exception;

public class CouponNotAllowedInCountryException extends RuntimeException {
  public CouponNotAllowedInCountryException(String code, String country) {
    super("Coupon " + code + " is not allowed in country: " + country);
  }
}
