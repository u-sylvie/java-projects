package com.eucl.prepaid.controller;

import com.eucl.prepaid.dto.token.TokenPurchaseRequest;
import com.eucl.prepaid.dto.token.TokenResponse;
import com.eucl.prepaid.dto.token.TokenValidationResponse;
import com.eucl.prepaid.service.impl.TokenService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tokens")
public class TokenController {

    private final TokenService tokenService;

    public TokenController(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @PostMapping("/purchase")
    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    public ResponseEntity<TokenResponse> purchase(@Valid @RequestBody TokenPurchaseRequest request, Authentication authentication) {
        return ResponseEntity.ok(tokenService.purchase(request, authentication));
    }

    @GetMapping("/validate/{token}")
    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    public ResponseEntity<TokenValidationResponse> validate(@PathVariable String token) {
        return ResponseEntity.ok(tokenService.validateToken(token));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    public ResponseEntity<List<TokenResponse>> byMeter(@RequestParam String meterNumber, Authentication authentication) {
        return ResponseEntity.ok(tokenService.byMeter(meterNumber, authentication));
    }
}
