package com.kasprzak.kamil.CouponApp.controller;

import com.kasprzak.kamil.CouponApp.cqrs.command.CreateCouponCommand;
import com.kasprzak.kamil.CouponApp.cqrs.command.UseCouponCommand;
import com.kasprzak.kamil.CouponApp.dto.request.CreateCouponRequest;
import com.kasprzak.kamil.CouponApp.dto.request.UseCouponRequest;
import com.kasprzak.kamil.CouponApp.dto.response.CouponDetailsDto;
import com.kasprzak.kamil.CouponApp.service.CouponCommandServiceImpl;
import com.kasprzak.kamil.CouponApp.service.CouponQueryServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class CouponV1Controller implements CouponV1ControllerApi {

    private final CouponQueryServiceImpl queryService;
    private final CouponCommandServiceImpl commandService;

    @Override
    public ResponseEntity<CouponDetailsDto> createCoupon(@RequestBody @Valid CreateCouponRequest request) {
        var command = CreateCouponCommand.builder().code(request.code()).maxUses(request.maxUses()).countryCode(request.country()).build();
        var commandResult = commandService.createCoupon(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(commandResult);
    }

    @Override
    public CouponDetailsDto useCoupon(@RequestBody @Valid UseCouponRequest request,
                                      HttpServletRequest servletRequest) {
        String clientIp = servletRequest.getRemoteAddr();
        var command = UseCouponCommand.builder().couponCode(request.couponCode()).userId(request.userId()).clientIp(clientIp).build();
        return commandService.useCoupon(command);
    }

    @Override
    public CouponDetailsDto getCoupon(@PathVariable String code) {
        return queryService.getCouponByCode(code);
    }

//    @GetMapping
//    public Page<CouponDto> listCoupons(@RequestParam(defaultValue = "0") int page,
//                                       @RequestParam(defaultValue = "10") int size) {
//        return queryService.listCoupons(page, size);
//    }
}
