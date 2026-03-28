package com.kasprzak.kamil.CouponApp.service;

import com.kasprzak.kamil.CouponApp.cqrs.command.CreateCouponCommand;
import com.kasprzak.kamil.CouponApp.cqrs.command.UseCouponCommand;
import com.kasprzak.kamil.CouponApp.dto.response.CouponDetailsDto;
import com.kasprzak.kamil.CouponApp.entity.Coupon;
import com.kasprzak.kamil.CouponApp.entity.CouponUsage;
import com.kasprzak.kamil.CouponApp.exception.*;
import com.kasprzak.kamil.CouponApp.mapper.CouponMapper;
import com.kasprzak.kamil.CouponApp.projection.CouponProjection;
import com.kasprzak.kamil.CouponApp.repository.CouponRepository;
import com.kasprzak.kamil.CouponApp.repository.CouponUsageRepository;
import com.kasprzak.kamil.CouponApp.utils.ClientIpUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class CouponCommandServiceImpl implements CouponCommandService{

    private final ClientIpUtils clientIpUtils;
    private final CouponRepository couponRepository;
    private final CouponUsageRepository usageRepository;

    @Override
    @Transactional
    public CouponDetailsDto createCoupon(final CreateCouponCommand command) {
        String code = command.code();
        log.info("Creating coupon with code {}", code);
        if (couponRepository.existsByCodeIgnoreCase(code)) {
            throw new CouponAlreadyExistsException(code);
        }
        Coupon coupon = CouponMapper.INSTANCE.toCoupon(command);
        couponRepository.save(coupon);
        return CouponMapper.INSTANCE.toCouponDetailsDto(coupon, 0L);
    }

    @Override
    @Transactional
    public CouponDetailsDto useCoupon(final UseCouponCommand command) {
        String code = command.couponCode();
        String userId = command.userId();
        log.info("User {} is trying to use coupon {}", command.userId(), code);

        CouponProjection couponProjection = couponRepository.findCouponWithUsageInfo(code, userId)
                .orElseThrow(() -> new CouponNotFoundException(code));

        if (couponProjection.getAlreadyUsed()) {
            throw new CouponAlreadyUsedByUserException(code, userId);
        }

        Coupon coupon = couponProjection.getCoupon();
        if (couponProjection.getUsageCount() >= coupon.getMaxUses()) {
            throw new CouponMaxUsageReachedException(code);
        }

        String country = clientIpUtils.getCountryByIp(command.clientIp());
        if (!couponProjection.getCoupon().getCountryCode().equalsIgnoreCase(country)) {
            throw new CouponNotAllowedInCountryException(code, country);
        }

        CouponUsage usage = new CouponUsage();
        usage.setCoupon(coupon);
        usage.setUserId(userId);
        usageRepository.save(usage);


        return CouponMapper.INSTANCE.toCouponDetailsDto(coupon, couponProjection.getUsageCount() + 1);
    }
}
