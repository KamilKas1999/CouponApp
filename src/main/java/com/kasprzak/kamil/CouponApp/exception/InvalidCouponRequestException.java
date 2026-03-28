package com.kasprzak.kamil.CouponApp.exception;

public class InvalidCouponRequestException extends RuntimeException {
  public InvalidCouponRequestException(String message) {
    super(message);
  }
}
