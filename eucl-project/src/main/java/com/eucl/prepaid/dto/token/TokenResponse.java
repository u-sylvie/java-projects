package com.eucl.prepaid.dto.token;

import com.eucl.prepaid.enums.TokenStatus;

import java.time.LocalDateTime;

public class TokenResponse {
    private String meterNumber;
    private String token;
    private String formattedToken;
    private TokenStatus tokenStatus;
    private Integer tokenValueDays;
    private Integer amount;
    private LocalDateTime purchasedDate;

    public TokenResponse(String meterNumber, String token, String formattedToken, TokenStatus tokenStatus, Integer tokenValueDays, Integer amount, LocalDateTime purchasedDate) {
        this.meterNumber = meterNumber;
        this.token = token;
        this.formattedToken = formattedToken;
        this.tokenStatus = tokenStatus;
        this.tokenValueDays = tokenValueDays;
        this.amount = amount;
        this.purchasedDate = purchasedDate;
    }

    public String getMeterNumber() {
        return meterNumber;
    }

    public String getToken() {
        return token;
    }

    public String getFormattedToken() {
        return formattedToken;
    }

    public TokenStatus getTokenStatus() {
        return tokenStatus;
    }

    public Integer getTokenValueDays() {
        return tokenValueDays;
    }

    public Integer getAmount() {
        return amount;
    }

    public LocalDateTime getPurchasedDate() {
        return purchasedDate;
    }
}
