package com.kasprzak.kamil.CouponApp.utils;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("test")
public class ClientIpUtilsMock implements ClientIpUtils{

    @Override
    public String getCountryByIp(String ip) {
        return "PL";
    }

}
