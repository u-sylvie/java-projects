package com.eucl.prepaid.controller;

import com.eucl.prepaid.dto.common.MessageResponse;
import com.eucl.prepaid.dto.meter.MeterRegistrationRequest;
import com.eucl.prepaid.service.impl.MeterService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/meters")
public class MeterController {

    private final MeterService meterService;

    public MeterController(MeterService meterService) {
        this.meterService = meterService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MessageResponse> register(@Valid @RequestBody MeterRegistrationRequest request) {
        return ResponseEntity.ok(meterService.register(request));
    }
}
