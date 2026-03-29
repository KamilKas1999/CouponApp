package com.kasprzak.kamil.CouponApp.service;

import com.kasprzak.kamil.CouponApp.dto.response.CouponDetailsDto;
import com.kasprzak.kamil.CouponApp.dto.response.CouponDto;
import org.springframework.data.domain.Page;

public interface CouponQueryService {

    CouponDetailsDto getCouponByCode(String code);

//    Page<CouponDto> listCoupons(int page, int size);
}
