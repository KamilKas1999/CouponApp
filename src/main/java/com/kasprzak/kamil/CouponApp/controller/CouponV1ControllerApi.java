package com.kasprzak.kamil.CouponApp.controller;


import com.kasprzak.kamil.CouponApp.dto.request.CreateCouponRequest;
import com.kasprzak.kamil.CouponApp.dto.request.UseCouponRequest;
import com.kasprzak.kamil.CouponApp.dto.response.CouponDetailsDto;
import com.kasprzak.kamil.CouponApp.dto.response.CouponIdDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/v1/coupons")
public interface CouponV1ControllerApi {

    @Operation(summary = "Create new coupon")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Coupon created"),
            @ApiResponse(responseCode = "400", description = "Invalid request body")
    })
    @PostMapping
    ResponseEntity<CouponIdDto> createCoupon(@RequestBody CreateCouponRequest request);

    @Operation(summary = "Find coupon by code")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Coupon found"),
            @ApiResponse(responseCode = "400", description = "Invalid request body"),
            @ApiResponse(responseCode = "404", description = "Coupon not found")
    })
    @GetMapping("/{code}")
    CouponDetailsDto getCoupon(@PathVariable String code);

    @Operation(summary = "Use coupon")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Coupon used"),
            @ApiResponse(responseCode = "400", description = "Invalid request body"),
            @ApiResponse(responseCode = "404", description = "Coupon not found"),
            @ApiResponse(responseCode = "409", description = "Coupon used by user or max limit exceed")
    })
    @PostMapping("/use")
    ResponseEntity<Void> useCoupon(UseCouponRequest request,
                               HttpServletRequest servletRequest);
}
