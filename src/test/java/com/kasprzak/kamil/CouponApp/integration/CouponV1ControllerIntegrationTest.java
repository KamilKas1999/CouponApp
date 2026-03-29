package com.kasprzak.kamil.CouponApp.integration;

import com.kasprzak.kamil.CouponApp.entity.Coupon;
import com.kasprzak.kamil.CouponApp.entity.CouponUsage;
import com.kasprzak.kamil.CouponApp.repository.CouponRepository;
import com.kasprzak.kamil.CouponApp.repository.CouponUsageRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Testcontainers
@SpringBootTest
@AutoConfigureMockMvc
public class CouponV1ControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CouponRepository couponRepository;

    @Autowired
    private CouponUsageRepository couponUsageRepository;

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");

    @DynamicPropertySource
    static void datasourceConfig(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @BeforeEach
    void cleanDb() {
        couponRepository.deleteAll();
    }

    @Test
    void shouldCreateCoupon() throws Exception {
        //given
        String requestJson = """
            {
                "code": "NEWCOUPON",
                "maxUses": 5,
                "country": "PL"
            }
        """;

        // when
        mockMvc.perform(post("/api/v1/coupons")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value("NEWCOUPON"));

        // then
        assertTrue(couponRepository.existsByCodeIgnoreCase("NEWCOUPON"));
    }

    @Test
    void shouldReturnConflict_whenCouponExist() throws Exception {
        // given
        var existingCoupon = Coupon.builder()
                .code("DUPLICATE")
                .maxUses(5)
                .countryCode("PL")
                .build();
        couponRepository.save(existingCoupon);

        String requestJson = """
                    {
                        "code": "DUPLICATE",
                        "maxUses": 10,
                        "country": "PL"
                    }
                """;

        // when + then
        mockMvc.perform(post("/api/v1/coupons")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isConflict());
    }

    @Test
    void shouldReturnCoupon() throws Exception {
        // given
        var coupon = Coupon.builder()
                .code("TEST")
                .maxUses(5)
                .countryCode("PL")
                .build();
        coupon = couponRepository.save(coupon);

        // when + then
        mockMvc.perform(get("/api/v1/coupons/{code}", coupon.getCode())
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("TEST"))
                .andExpect(jsonPath("$.maxUses").value(5))
                .andExpect(jsonPath("$.countryCode").value("PL"));
    }

    @Test
    void shouldReturnNotFound_whenCouponNotExist() throws Exception {
        // given
        String notExistentCode = "notExistentCode";

        // when + then
        mockMvc.perform(get("/api/v1/coupons/{code}", notExistentCode)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldUseCoupon() throws Exception {
        var coupon = Coupon.builder()
                .code("TEST")
                .maxUses(5)
                .countryCode("PL")
                .build();
        couponRepository.save(coupon);

        String requestBody = """
            {"userId": "73d247d9-cb3e-4261-ab62-a94936ee3e65", "couponCode": "TEST"}
        """;

        mockMvc.perform(post("/api/v1/coupons/use")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("TEST"))
                .andExpect(jsonPath("$.maxUses").value(5))
                .andExpect(jsonPath("$.countryCode").value("PL"));
    }

    @Test
    void shouldReturnNotFound_whenUsedCouponNotExist() throws Exception {
        String requestBody = """
            {"userId": "73d247d9-cb3e-4261-ab62-a94936ee3e65", "couponCode": "UNKNOWN"}
        """;

        mockMvc.perform(post("/api/v1/coupons/use")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturnConflict_whenAlreadyUsedByUser() throws Exception {
        var coupon = Coupon.builder()
                .code("TEST123")
                .maxUses(5)
                .countryCode("PL")
                .build();
        coupon = couponRepository.save(coupon);

        couponUsageRepository.save(CouponUsage.builder()
                .coupon(coupon)
                .userId(UUID.fromString("73d247d9-cb3e-4261-ab62-a94936ee3e65"))
                .build());

        String requestBody = """
            {"userId": "73d247d9-cb3e-4261-ab62-a94936ee3e65", "couponCode": "TEST123"}
        """;

        mockMvc.perform(post("/api/v1/coupons/use")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isConflict());
    }

    @Test
    void shouldReturnConflict_whenMaxUsesReached() throws Exception {
        Coupon coupon = Coupon.builder()
                .code("TEST123")
                .maxUses(2)
                .countryCode("PL")
                .build();
        coupon = couponRepository.save(coupon);

        couponUsageRepository.save(CouponUsage.builder().coupon(coupon).userId(UUID.randomUUID()).build());
        couponUsageRepository.save(CouponUsage.builder().coupon(coupon).userId(UUID.randomUUID()).build());

        String requestBody = """
            {"userId": "73d247d9-cb3e-4261-ab62-a94936ee3e65", "code": "TEST123"}
        """;

        mockMvc.perform(post("/api/v1/coupons/use")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }
}
