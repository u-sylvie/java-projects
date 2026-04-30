package com.eucl.prepaid.service.impl;

import com.eucl.prepaid.dto.token.TokenPurchaseRequest;
import com.eucl.prepaid.dto.token.TokenResponse;
import com.eucl.prepaid.dto.token.TokenValidationResponse;
import com.eucl.prepaid.entity.Meter;
import com.eucl.prepaid.entity.PurchasedToken;
import com.eucl.prepaid.entity.User;
import com.eucl.prepaid.enums.TokenStatus;
import com.eucl.prepaid.exception.BadRequestException;
import com.eucl.prepaid.exception.NotFoundException;
import com.eucl.prepaid.repository.MeterRepository;
import com.eucl.prepaid.repository.PurchasedTokenRepository;
import com.eucl.prepaid.repository.UserRepository;
import com.eucl.prepaid.util.TokenUtils;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TokenService {
    private static final int MAX_DAYS = 5 * 365;

    private final MeterRepository meterRepository;
    private final PurchasedTokenRepository purchasedTokenRepository;
    private final UserRepository userRepository;

    public TokenService(MeterRepository meterRepository, PurchasedTokenRepository purchasedTokenRepository, UserRepository userRepository) {
        this.meterRepository = meterRepository;
        this.purchasedTokenRepository = purchasedTokenRepository;
        this.userRepository = userRepository;
    }

    public TokenResponse purchase(TokenPurchaseRequest request, Authentication authentication) {
        if (request.getAmount() % 100 != 0) {
            throw new BadRequestException("Amount must be a multiple of 100 RWF");
        }
        int days = request.getAmount() / 100;
        if (days > MAX_DAYS) {
            throw new BadRequestException("Token days cannot exceed 5 years (1825 days)");
        }

        Meter meter = meterRepository.findByMeterNumber(request.getMeterNumber())
                .orElseThrow(() -> new NotFoundException("Meter not found"));

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new NotFoundException("Authenticated user not found"));

        boolean admin = user.getRoles().stream().anyMatch(r -> "ROLE_ADMIN".equals(r.getName().name()));
        if (!admin && !meter.getOwner().getId().equals(user.getId())) {
            throw new BadRequestException("You can only purchase tokens for your own meter");
        }

        PurchasedToken token = new PurchasedToken();
        token.setMeterNumber(request.getMeterNumber());
        token.setToken(generateUniqueToken());
        token.setTokenStatus(TokenStatus.NEW);
        token.setTokenValueDays(days);
        token.setAmount(request.getAmount());
        token.setPurchasedDate(LocalDateTime.now());
        token.setExpiresAt(LocalDateTime.now().plusDays(days));
        purchasedTokenRepository.save(token);
        return map(token);
    }

    public TokenValidationResponse validateToken(String tokenValue) {
        PurchasedToken token = purchasedTokenRepository.findByToken(tokenValue)
                .orElseThrow(() -> new NotFoundException("Token not found"));
        if (token.getExpiresAt().isBefore(LocalDateTime.now())) {
            token.setTokenStatus(TokenStatus.EXPIRED);
            purchasedTokenRepository.save(token);
        }

        return new TokenValidationResponse(
                TokenUtils.formatToken(token.getToken()),
                token.getTokenValueDays(),
                token.getTokenStatus().name()
        );
    }

    public List<TokenResponse> byMeter(String meterNumber, Authentication authentication) {
        Meter meter = meterRepository.findByMeterNumber(meterNumber)
                .orElseThrow(() -> new NotFoundException("Meter not found"));
        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new NotFoundException("Authenticated user not found"));

        boolean admin = user.getRoles().stream().anyMatch(r -> "ROLE_ADMIN".equals(r.getName().name()));
        if (!admin && !meter.getOwner().getId().equals(user.getId())) {
            throw new BadRequestException("You are not allowed to view this meter tokens");
        }

        return purchasedTokenRepository.findByMeterNumberOrderByPurchasedDateDesc(meterNumber)
                .stream()
                .map(this::map)
                .toList();
    }

    private String generateUniqueToken() {
        String token;
        do {
            token = TokenUtils.generate16DigitToken();
        } while (purchasedTokenRepository.findByToken(token).isPresent());
        return token;
    }

    private TokenResponse map(PurchasedToken token) {
        return new TokenResponse(
                token.getMeterNumber(),
                token.getToken(),
                TokenUtils.formatToken(token.getToken()),
                token.getTokenStatus(),
                token.getTokenValueDays(),
                token.getAmount(),
                token.getPurchasedDate()
        );
    }
}
