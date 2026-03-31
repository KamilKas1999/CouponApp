package com.kasprzak.kamil.CouponApp.service;

import com.kasprzak.kamil.CouponApp.cqrs.command.CreateCouponCommand;
import com.kasprzak.kamil.CouponApp.cqrs.command.UseCouponCommand;
import com.kasprzak.kamil.CouponApp.dto.response.CouponIdDto;

public interface CouponCommandService {

    CouponIdDto createCoupon(final CreateCouponCommand command);

    void useCoupon(final UseCouponCommand command);
}
