package com.kasprzak.kamil.CouponApp.projection;

import com.kasprzak.kamil.CouponApp.entity.Coupon;

public interface CouponWithUsageCountProjection {
    Coupon getCoupon();
    long getUsageCount();
}
