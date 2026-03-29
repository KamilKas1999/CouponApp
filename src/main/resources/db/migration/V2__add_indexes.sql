CREATE UNIQUE INDEX idx_coupons_code ON coupons (code);

CREATE INDEX idx_coupon_usages_coupon_id ON coupon_usages (coupon_id);