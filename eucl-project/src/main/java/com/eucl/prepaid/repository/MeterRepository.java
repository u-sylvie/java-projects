package com.eucl.prepaid.repository;

import com.eucl.prepaid.entity.Meter;
import com.eucl.prepaid.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MeterRepository extends JpaRepository<Meter, Long> {
    boolean existsByMeterNumber(String meterNumber);

    Optional<Meter> findByMeterNumber(String meterNumber);

    List<Meter> findByOwner(User owner);
}
