package com.kasprzak.kamil.CouponApp.unit.utils.mapper;

import com.kasprzak.kamil.CouponApp.dto.response.CouponUsageDto;
import com.kasprzak.kamil.CouponApp.entity.CouponUsage;
import com.kasprzak.kamil.CouponApp.mapper.CouponUsageMapper;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class CouponUsageMapperTest {

    @Test
    void shouldMapCouponUsageToDto() {
        // given
        CouponUsage usage = CouponUsage.builder()
                .id(UUID.randomUUID())
                .userId(UUID.randomUUID())
                .usedAt(LocalDateTime.now())
                .build();

        // when
        CouponUsageDto result = CouponUsageMapper.INSTANCE.toDto(usage);

        // then
        assertNotNull(result);
        assertEquals(usage.getId(), result.id());
        assertEquals(usage.getUserId(), result.userId());
        assertEquals(usage.getUsedAt(), result.usedAt());
    }

}