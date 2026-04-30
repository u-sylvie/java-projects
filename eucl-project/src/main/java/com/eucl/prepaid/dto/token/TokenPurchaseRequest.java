package com.eucl.prepaid.dto.token;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class TokenPurchaseRequest {

    @NotBlank
    @Pattern(regexp = "^[A-Za-z0-9]{6}$", message = "Meter number must be exactly 6 letters/numbers")
    private String meterNumber;

    @Min(value = 100, message = "Minimum amount is 100 RWF")
    private Integer amount;

    public String getMeterNumber() {
        return meterNumber;
    }

    public void setMeterNumber(String meterNumber) {
        this.meterNumber = meterNumber;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }
}
