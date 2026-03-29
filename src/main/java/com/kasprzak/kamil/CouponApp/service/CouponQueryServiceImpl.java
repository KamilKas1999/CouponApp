package com.kasprzak.kamil.CouponApp.service;

import com.kasprzak.kamil.CouponApp.dto.response.CouponDetailsDto;
import com.kasprzak.kamil.CouponApp.dto.response.CouponDto;
import com.kasprzak.kamil.CouponApp.entity.Coupon;
import com.kasprzak.kamil.CouponApp.exception.CouponNotFoundException;
import com.kasprzak.kamil.CouponApp.mapper.CouponMapper;
import com.kasprzak.kamil.CouponApp.projection.CouponWithUsageCountProjection;
import com.kasprzak.kamil.CouponApp.repository.CouponRepository;
import com.kasprzak.kamil.CouponApp.repository.CouponUsageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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

//    @Override
//    public Page<CouponDto> listCoupons(final int page, final int size) {
//        return couponRepository.findAll(PageRequest.of(page, size))
//                .map(CouponMapper.INSTANCE::toCouponDto);
//    }
}
