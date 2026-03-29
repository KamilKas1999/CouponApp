package com.kasprzak.kamil.CouponApp.unit.utils;

import com.kasprzak.kamil.CouponApp.utils.ClientIpUtils;
import com.kasprzak.kamil.CouponApp.utils.ClientIpUtilsMock;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClientIpUtilsMockTest {

    private final ClientIpUtils clientIpUtils = new ClientIpUtilsMock();

    @Test
    void shouldReturnPL_forAnyIp() {
        // given
        String ip = "1.2.3.4";

        // when
        String country = clientIpUtils.getCountryByIp(ip);

        // then
        assertEquals("PL", country);
    }

    @Test
    void shouldReturnPL_forUSIp() {
        // given
        String ip = "8.8.8.8";

        // when
        String country = clientIpUtils.getCountryByIp(ip);

        // then
        assertEquals("PL", country);
    }
}