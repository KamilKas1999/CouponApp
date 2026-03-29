package com.kasprzak.kamil.CouponApp.repository;

import com.kasprzak.kamil.CouponApp.entity.Coupon;
import com.kasprzak.kamil.CouponApp.projection.CouponProjection;
import com.kasprzak.kamil.CouponApp.projection.CouponWithUsageCountProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CouponRepository extends JpaRepository<Coupon, UUID> {

    boolean existsByCodeIgnoreCase(String code);

    @Query("""
        SELECT c AS coupon,
               COUNT(c) AS usageCount
        FROM Coupon c
        LEFT JOIN c.usages u
        WHERE LOWER(c.code) = LOWER(:code)
        GROUP BY c
    """)
    Optional<CouponWithUsageCountProjection> findCouponWithUsageCountByCode(@Param("code") String code);

    @Query("""
        SELECT c AS coupon,
               COUNT(c) AS usageCount,
               SUM(CASE WHEN u.userId = :userId THEN 1 ELSE 0 END) > 0 AS alreadyUsed
        FROM Coupon c
        LEFT JOIN c.usages u
        WHERE LOWER(c.code) = LOWER(:code)
        GROUP BY c
    """)
    Optional<CouponProjection> findCouponWithUsageInfo(@Param("code") String code, @Param("userId") UUID userId);


}
