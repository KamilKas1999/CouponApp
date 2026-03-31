package com.kasprzak.kamil.CouponApp.service;

import com.kasprzak.kamil.CouponApp.dto.response.CouponDetailsDto;

public interface CouponQueryService {

    CouponDetailsDto getCouponByCode(String code);
}
