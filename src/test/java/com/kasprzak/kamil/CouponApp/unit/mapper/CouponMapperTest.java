package com.kasprzak.kamil.CouponApp.unit.mapper;

import com.kasprzak.kamil.CouponApp.cqrs.command.CreateCouponCommand;
import com.kasprzak.kamil.CouponApp.dto.response.CouponDetailsDto;
import com.kasprzak.kamil.CouponApp.entity.Coupon;
import com.kasprzak.kamil.CouponApp.mapper.CouponMapper;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CouponMapperTest {


    @Test
    void shouldMapCreateCouponCommandToCoupon() {
        // given
        var command = CreateCouponCommand.builder()
                .couponCode("CODE")
                .maxUses(100)
                .countryCode("PL")
                .build();

        // when
        Coupon result = CouponMapper.INSTANCE.toCoupon(command);

        // then
        assertNotNull(result);
        assertEquals(command.couponCode(), result.getCode());
        assertTrue(result.getUsages().isEmpty());
        assertNull(result.getId());
        assertNull(result.getVersion());
        assertNull(result.getCreatedAt());
        assertNull(result.getUpdatedAt());
    }

    @Test
    void shouldMapCouponToCouponDetailsDtoWithUsageCount() {
        // given
        var coupon = new Coupon();
        coupon.setId(UUID.randomUUID());
        coupon.setCode("TEST456");

        long usageCount = 5L;

        // when
        CouponDetailsDto result = CouponMapper.INSTANCE.toCouponDetailsDto(coupon, usageCount);

        // then
        assertNotNull(result);
        assertEquals(coupon.getCode(), result.code());
        assertEquals(usageCount, result.currentUsage());
    }
}