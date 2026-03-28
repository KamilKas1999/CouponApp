package com.kasprzak.kamil.CouponApp.controller;

import com.kasprzak.kamil.CouponApp.cqrs.command.CreateCouponCommand;
import com.kasprzak.kamil.CouponApp.cqrs.command.UseCouponCommand;
import com.kasprzak.kamil.CouponApp.dto.request.CreateCouponRequest;
import com.kasprzak.kamil.CouponApp.dto.request.UseCouponRequest;
import com.kasprzak.kamil.CouponApp.dto.response.CouponDetailsDto;
import com.kasprzak.kamil.CouponApp.dto.response.CouponDto;
import com.kasprzak.kamil.CouponApp.service.CouponCommandServiceImpl;
import com.kasprzak.kamil.CouponApp.service.CouponQueryServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/coupons")
public class CouponController {

    private final CouponQueryServiceImpl queryService;
    private final CouponCommandServiceImpl commandService;

    @PostMapping
    public CouponDetailsDto createCoupon(@RequestBody @Valid CreateCouponRequest request) {
        var command = CreateCouponCommand.builder().code(request.code()).maxUses(request.maxUses()).countryCode(request.country()).build();
        return commandService.createCoupon(command);
    }

    @PostMapping("/use")
    public CouponDetailsDto useCoupon(@RequestBody @Valid UseCouponRequest request,
                                      HttpServletRequest servletRequest) {
        String clientIp = servletRequest.getRemoteAddr();
        var command = UseCouponCommand.builder().couponCode(request.couponCode()).userId(request.userId()).clientIp(clientIp).build();
        return commandService.useCoupon(command);
    }

    @GetMapping("/{code}")
    public CouponDetailsDto getCoupon(@PathVariable String code) {
        return queryService.getCouponByCode(code);
    }

    @GetMapping
    public Page<CouponDto> listCoupons(@RequestParam(defaultValue = "0") int page,
                                       @RequestParam(defaultValue = "10") int size) {
        return queryService.listCoupons(page, size);
    }
}
