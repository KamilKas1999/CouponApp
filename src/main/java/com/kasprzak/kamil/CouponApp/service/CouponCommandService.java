package com.kasprzak.kamil.CouponApp.service;

import com.kasprzak.kamil.CouponApp.cqrs.command.CreateCouponCommand;
import com.kasprzak.kamil.CouponApp.cqrs.command.UseCouponCommand;
import com.kasprzak.kamil.CouponApp.dto.response.CouponDetailsDto;

public interface CouponCommandService {

    CouponDetailsDto createCoupon(final CreateCouponCommand command);

    CouponDetailsDto useCoupon(final UseCouponCommand command);
}
