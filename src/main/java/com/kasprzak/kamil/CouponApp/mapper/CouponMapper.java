package com.kasprzak.kamil.CouponApp.mapper;

import com.kasprzak.kamil.CouponApp.cqrs.command.CreateCouponCommand;
import com.kasprzak.kamil.CouponApp.dto.response.CouponDetailsDto;
import com.kasprzak.kamil.CouponApp.dto.response.CouponDto;
import com.kasprzak.kamil.CouponApp.entity.Coupon;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;


@Mapper(componentModel = "spring", uses = {CouponUsageMapper.class}, builder = @Builder(disableBuilder = true))
public interface CouponMapper {

    CouponMapper INSTANCE = Mappers.getMapper(CouponMapper.class);

    CouponDto toCouponDto(Coupon coupon);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "usages", ignore = true)
    Coupon toCoupon(CreateCouponCommand command);

    @Mapping(target = "currentUsage", source = "usageCount")
    CouponDetailsDto toCouponDetailsDto(Coupon coupon, long usageCount);
}
