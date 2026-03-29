package com.kasprzak.kamil.CouponApp.repository;

import com.kasprzak.kamil.CouponApp.entity.CouponUsage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface CouponUsageRepository extends JpaRepository<CouponUsage, UUID> {


}
