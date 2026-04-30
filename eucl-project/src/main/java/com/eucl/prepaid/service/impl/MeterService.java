package com.eucl.prepaid.service.impl;

import com.eucl.prepaid.dto.common.MessageResponse;
import com.eucl.prepaid.dto.meter.MeterRegistrationRequest;
import com.eucl.prepaid.entity.Meter;
import com.eucl.prepaid.entity.User;
import com.eucl.prepaid.exception.BadRequestException;
import com.eucl.prepaid.exception.NotFoundException;
import com.eucl.prepaid.repository.MeterRepository;
import com.eucl.prepaid.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class MeterService {

    private final MeterRepository meterRepository;
    private final UserRepository userRepository;

    public MeterService(MeterRepository meterRepository, UserRepository userRepository) {
        this.meterRepository = meterRepository;
        this.userRepository = userRepository;
    }

    public MessageResponse register(MeterRegistrationRequest request) {
        if (meterRepository.existsByMeterNumber(request.getMeterNumber())) {
            throw new BadRequestException("Meter number already exists");
        }

        User owner = userRepository.findByEmail(request.getUserEmail())
                .orElseThrow(() -> new NotFoundException("User with email not found"));

        Meter meter = new Meter();
        meter.setMeterNumber(request.getMeterNumber());
        meter.setOwner(owner);
        meterRepository.save(meter);
        return new MessageResponse("Meter registered successfully");
    }
}
