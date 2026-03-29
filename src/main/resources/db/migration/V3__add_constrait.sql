ALTER TABLE coupon_usages
ADD CONSTRAINT uq_coupon_usages_user_coupon UNIQUE (user_id, coupon_id);