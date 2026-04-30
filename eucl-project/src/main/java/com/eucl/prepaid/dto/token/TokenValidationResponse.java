package com.eucl.prepaid.dto.token;

public class TokenValidationResponse {
    private String formattedToken;
    private Integer tokenValueDays;
    private String tokenStatus;

    public TokenValidationResponse(String formattedToken, Integer tokenValueDays, String tokenStatus) {
        this.formattedToken = formattedToken;
        this.tokenValueDays = tokenValueDays;
        this.tokenStatus = tokenStatus;
    }

    public String getFormattedToken() {
        return formattedToken;
    }

    public Integer getTokenValueDays() {
        return tokenValueDays;
    }

    public String getTokenStatus() {
        return tokenStatus;
    }
}
