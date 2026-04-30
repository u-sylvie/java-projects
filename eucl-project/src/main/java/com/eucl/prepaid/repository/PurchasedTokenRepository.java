package com.eucl.prepaid.repository;

import com.eucl.prepaid.entity.PurchasedToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PurchasedTokenRepository extends JpaRepository<PurchasedToken, Long> {
    Optional<PurchasedToken> findByToken(String token);

    List<PurchasedToken> findByMeterNumberOrderByPurchasedDateDesc(String meterNumber);
}
