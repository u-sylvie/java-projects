package com.eucl.prepaid.dto.meter;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class MeterRegistrationRequest {

    @NotBlank
    @Pattern(regexp = "^[0-9]{6}$", message = "Meter number must be exactly 6 digits")
    private String meterNumber;

    @NotBlank
    @Email
    private String userEmail;

    public String getMeterNumber() {
        return meterNumber;
    }

    public void setMeterNumber(String meterNumber) {
        this.meterNumber = meterNumber;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }
}
