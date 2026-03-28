package com.kasprzak.kamil.CouponApp.mapper;

import com.kasprzak.kamil.CouponApp.dto.response.CouponUsageDto;
import com.kasprzak.kamil.CouponApp.entity.CouponUsage;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CouponUsageMapper {

    CouponUsageMapper INSTANCE = Mappers.getMapper(CouponUsageMapper.class);

    CouponUsageDto toDto(CouponUsage usage);
}
