package com.kasprzak.kamil.CouponApp.unit.utils;

import com.kasprzak.kamil.CouponApp.config.ClientIpConfig;
import com.kasprzak.kamil.CouponApp.exception.CountryDetectionException;
import com.kasprzak.kamil.CouponApp.utils.ClientIpUtilsImpl;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.web.client.RestTemplate;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClientIpUtilsImplTest {

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private ClientIpConfig clientIpConfig;

    @InjectMocks
    private ClientIpUtilsImpl clientIpUtils;

    @Test
    void shouldGetCountry_whenResponseSuccess() {
        // given
        var mockResponse =  mock(ClientIpUtilsImpl.IpApiResponse.class);
        when(mockResponse.getStatus()).thenReturn("success");
        when(mockResponse.getCountryCode()).thenReturn("PL");

        when(clientIpConfig.getIpApiUrl()).thenReturn("url");
        when(restTemplate.getForObject(anyString(), any()))
                .thenReturn(mockResponse);

        // when
        String countryCode = clientIpUtils.getCountryByIp("1.2.3.4");

        // then
        assertEquals("PL", countryCode);
        verify(restTemplate).getForObject(anyString(), eq(ClientIpUtilsImpl.IpApiResponse.class));
    }

    @Test
    void shouldThrowException_whenResponseFailed() {
        // given
        var mockResponse =  mock(ClientIpUtilsImpl.IpApiResponse.class);
        when(mockResponse.getStatus()).thenReturn("failed");

        when(clientIpConfig.getIpApiUrl()).thenReturn("url");
        when(restTemplate.getForObject(anyString(), any()))
                .thenReturn(mockResponse);

        // when + then
        assertThrows(CountryDetectionException.class, () -> clientIpUtils.getCountryByIp("1.2.3.4"));
        verify(restTemplate).getForObject(anyString(), eq(ClientIpUtilsImpl.IpApiResponse.class));
    }


}