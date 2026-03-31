package com.kasprzak.kamil.CouponApp.unit.service;

import com.kasprzak.kamil.CouponApp.cqrs.command.CreateCouponCommand;
import com.kasprzak.kamil.CouponApp.cqrs.command.UseCouponCommand;
import com.kasprzak.kamil.CouponApp.dto.response.CouponDetailsDto;
import com.kasprzak.kamil.CouponApp.dto.response.CouponIdDto;
import com.kasprzak.kamil.CouponApp.entity.Coupon;
import com.kasprzak.kamil.CouponApp.entity.CouponUsage;
import com.kasprzak.kamil.CouponApp.exception.CouponAlreadyExistsException;
import com.kasprzak.kamil.CouponApp.exception.CouponAlreadyUsedByUserException;
import com.kasprzak.kamil.CouponApp.exception.CouponMaxUsageReachedException;
import com.kasprzak.kamil.CouponApp.exception.CouponNotAllowedInCountryException;
import com.kasprzak.kamil.CouponApp.projection.CouponProjection;
import com.kasprzak.kamil.CouponApp.repository.CouponRepository;
import com.kasprzak.kamil.CouponApp.repository.CouponUsageRepository;
import com.kasprzak.kamil.CouponApp.service.CouponCommandServiceImpl;
import com.kasprzak.kamil.CouponApp.utils.ClientIpUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CouponCommandServiceImplTest {

    @Mock
    private ClientIpUtils clientIpUtils;

    @Mock
    private CouponRepository couponRepository;

    @Mock
    private CouponUsageRepository usageRepository;

    @InjectMocks
    private CouponCommandServiceImpl couponCommandService;

    @Test
    void shouldCreateCoupon() {
        // given
        CreateCouponCommand command = new CreateCouponCommand("123", 5, "PL");
        when(couponRepository.existsByCodeIgnoreCase("123")).thenReturn(false);
        when(couponRepository.save(any())).thenReturn(Coupon.builder().id(UUID.randomUUID()).build());

        // when
        CouponIdDto result = couponCommandService.createCoupon(command);

        // then
        assertNotNull(result);
        assertNotNull(result.id());

        verify(couponRepository).existsByCodeIgnoreCase("123");
        verify(couponRepository).save(any());
    }

    @Test
    void shouldThrowCouponAlreadyExistsException_whenCodeExists() {
        // given
        CreateCouponCommand command = new CreateCouponCommand("123", 5, "PL");
        when(couponRepository.existsByCodeIgnoreCase("123")).thenReturn(true);

        // when + then
        assertThrows(CouponAlreadyExistsException.class,
                () -> couponCommandService.createCoupon(command));

        verify(couponRepository).existsByCodeIgnoreCase("123");
        verify(couponRepository, never()).save(any());
    }

    @Test
    void shouldUseCoupon() {
        // given
        String code = "123";
        UUID userId = UUID.randomUUID();
        String clientIp = "1.2.3.4";

        Coupon coupon = new Coupon();
        coupon.setCode(code);
        coupon.setMaxUses(5);
        coupon.setCountryCode("PL");

        CouponProjection projection = mock(CouponProjection.class);
        when(projection.getCoupon()).thenReturn(coupon);
        when(projection.getUsageCount()).thenReturn(2L);
        when(projection.getAlreadyUsed()).thenReturn(false);

        when(couponRepository.findCouponWithUsageInfo(code, userId))
                .thenReturn(Optional.of(projection));
        when(clientIpUtils.getCountryByIp(clientIp)).thenReturn("PL");

        UseCouponCommand command = new UseCouponCommand(code, userId, clientIp);

        // when
        couponCommandService.useCoupon(command);

        // then
        verify(couponRepository).findCouponWithUsageInfo(code, userId);
        verify(clientIpUtils).getCountryByIp(clientIp);
        verify(usageRepository).save(any(CouponUsage.class));
    }

    @Test
    void shouldThrowAlreadyUsedException_ifUserAlreadyUsed() {
        // given
        String code = "ABC123";
        UUID userId = UUID.randomUUID();

        CouponProjection projection = mock(CouponProjection.class);
        when(projection.getAlreadyUsed()).thenReturn(true);
        when(couponRepository.findCouponWithUsageInfo(code, userId))
                .thenReturn(Optional.of(projection));

        UseCouponCommand command = new UseCouponCommand(code, userId, "1.2.3.4");

        // when + then
        assertThrows(CouponAlreadyUsedByUserException.class,
                () -> couponCommandService.useCoupon(command));
        verify(usageRepository, never()).save(any());
    }

    @Test
    void shouldThrowMaxUsageException_ifMaxUsesReached() {

        // given
        String code = "ABC123";
        UUID userId = UUID.randomUUID();

        Coupon coupon = new Coupon();
        coupon.setMaxUses(2);

        CouponProjection projection = mock(CouponProjection.class);
        when(projection.getAlreadyUsed()).thenReturn(false);
        when(projection.getUsageCount()).thenReturn(2L);
        when(projection.getCoupon()).thenReturn(coupon);

        when(couponRepository.findCouponWithUsageInfo(code, userId))
                .thenReturn(Optional.of(projection));

        UseCouponCommand command = new UseCouponCommand(code, userId, "1.2.3.4");

        // when + then
        assertThrows(CouponMaxUsageReachedException.class,
                () -> couponCommandService.useCoupon(command));
        verify(usageRepository, never()).save(any());
    }

    @Test
    void shouldThrowCountryException_ifCountryMismatch() {

        // given
        String code = "ABC123";
        UUID userId = UUID.randomUUID();

        Coupon coupon = new Coupon();
        coupon.setMaxUses(5);
        coupon.setCountryCode("PL");

        CouponProjection projection = mock(CouponProjection.class);
        when(projection.getAlreadyUsed()).thenReturn(false);
        when(projection.getUsageCount()).thenReturn(1L);
        when(projection.getCoupon()).thenReturn(coupon);

        when(couponRepository.findCouponWithUsageInfo(code, userId))
                .thenReturn(Optional.of(projection));
        when(clientIpUtils.getCountryByIp("1.2.3.4")).thenReturn("US");

        UseCouponCommand command = new UseCouponCommand(code, userId, "1.2.3.4");

        // when + then
        assertThrows(CouponNotAllowedInCountryException.class,
                () -> couponCommandService.useCoupon(command));
        verify(usageRepository, never()).save(any());
    }



}