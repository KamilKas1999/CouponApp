package com.kasprzak.kamil.CouponApp.unit.utils.service;

import com.kasprzak.kamil.CouponApp.dto.response.CouponDetailsDto;
import com.kasprzak.kamil.CouponApp.dto.response.CouponDto;
import com.kasprzak.kamil.CouponApp.entity.Coupon;
import com.kasprzak.kamil.CouponApp.exception.CouponNotFoundException;
import com.kasprzak.kamil.CouponApp.projection.CouponWithUsageCountProjection;
import com.kasprzak.kamil.CouponApp.repository.CouponRepository;
import com.kasprzak.kamil.CouponApp.repository.CouponUsageRepository;
import com.kasprzak.kamil.CouponApp.service.CouponQueryServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CouponQueryServiceImplTest {

    @Mock
    private CouponRepository couponRepository;

    @InjectMocks
    private CouponQueryServiceImpl couponQueryService;

    @Test
    void shouldReturnCouponDetailsDto(){
        // given
        String code = "ABC123";
        Coupon coupon = new Coupon();
        coupon.setCode(code);

        CouponWithUsageCountProjection projection = mock(CouponWithUsageCountProjection.class);
        when(projection.getCoupon()).thenReturn(coupon);
        when(projection.getUsageCount()).thenReturn(5L);

        when(couponRepository.findCouponWithUsageCountByCode(code)).thenReturn(Optional.of(projection));

        // when
        CouponDetailsDto result = couponQueryService.getCouponByCode(code);

        // then
        assertNotNull(result);
        assertEquals(code, result.code());
        assertEquals(5, result.currentUsage());
        verify(couponRepository).findCouponWithUsageCountByCode(code);
        verify(projection).getCoupon();
        verify(projection).getUsageCount();
    }

    @Test
    void shouldThrowException_whenCouponNotFound() {
        // given
        String code = "NONEXISTENT";
        when(couponRepository.findCouponWithUsageCountByCode(code)).thenReturn(Optional.empty());

        // when + then
        assertThrows(CouponNotFoundException.class, () -> couponQueryService.getCouponByCode(code));
        verify(couponRepository).findCouponWithUsageCountByCode(code);
    }

//    @Test
//    void shouldReturnCoupons() {
//        // given
//        Coupon coupon1 = new Coupon();
//        coupon1.setCode("C1");
//        Coupon coupon2 = new Coupon();
//        coupon2.setCode("C2");
//
//        Page<Coupon> page = new PageImpl<>(List.of(coupon1, coupon2));
//        when(couponRepository.findAll(PageRequest.of(0, 2))).thenReturn(page);
//
//        // when
//        Page<CouponDto> result = couponQueryService.listCoupons(0, 2);
//
//        // then
//        assertNotNull(result);
//        assertEquals(2, result.getContent().size());
//        assertEquals("C1", result.getContent().getFirst().code());
//        assertEquals("C2", result.getContent().getLast().code());
//        verify(couponRepository).findAll(PageRequest.of(0, 2));
//    }

}