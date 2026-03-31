package com.kasprzak.kamil.CouponApp.service;

import com.kasprzak.kamil.CouponApp.dto.response.CouponDetailsDto;
import com.kasprzak.kamil.CouponApp.exception.CouponNotFoundException;
import com.kasprzak.kamil.CouponApp.mapper.CouponMapper;
import com.kasprzak.kamil.CouponApp.projection.CouponWithUsageCountProjection;
import com.kasprzak.kamil.CouponApp.repository.CouponRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CouponQueryServiceImpl implements CouponQueryService{

    private final CouponRepository couponRepository;

    @Override
    public CouponDetailsDto getCouponByCode(final String code) {
       CouponWithUsageCountProjection coupon = couponRepository.findCouponWithUsageCountByCode(code)
                .orElseThrow(() -> new CouponNotFoundException(code));

        return CouponMapper.INSTANCE.toCouponDetailsDto(coupon.getCoupon(), coupon.getUsageCount());
    }
}
