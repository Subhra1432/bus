package com.busberry.repository;

import com.busberry.model.Coupon;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface CouponRepository extends MongoRepository<Coupon, String> {
    Optional<Coupon> findByCodeAndIsActiveTrue(String code);
    List<Coupon> findByIsActiveTrueAndValidFromLessThanEqualAndValidToGreaterThanEqual(
        LocalDate date1, LocalDate date2
    );
}

