package com.kasprzak.kamil.CouponApp.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "client.ip")
@Getter
@Setter
public class ClientIpConfig {
    private String ipApiUrl;
}
