package com.kasprzak.kamil.CouponApp.utils;

import com.kasprzak.kamil.CouponApp.config.ClientIpConfig;
import com.kasprzak.kamil.CouponApp.exception.CountryDetectionException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Component
@Profile("!test")
@RequiredArgsConstructor
public class ClientIpUtilsImpl implements ClientIpUtils {

    private final RestTemplate restTemplate;
    private final ClientIpConfig clientIpConfig;

    @Override
    @Cacheable(value = "ipCountryCache", key = "#ip")
    public String getCountryByIp(String ip) {
        String url = UriComponentsBuilder
                .fromUriString(clientIpConfig.getIpApiUrl())
                .buildAndExpand(ip)
                .toUriString();

        IpApiResponse response = restTemplate.getForObject(url, IpApiResponse.class);
        if (response != null && "success".equalsIgnoreCase(response.getStatus())) {
            return response.getCountryCode();
        }
        throw new CountryDetectionException("Unable to determine country from IP");
    }

    @Getter
    public static class IpApiResponse {
        private String status;
        private String country;
        private String countryCode;
    }
}
