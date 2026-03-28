package com.kasprzak.kamil.CouponApp.projection;

import com.kasprzak.kamil.CouponApp.entity.Coupon;

public interface CouponProjection {
    Coupon getCoupon();
    Long getUsageCount();
    Boolean getAlreadyUsed();
}
