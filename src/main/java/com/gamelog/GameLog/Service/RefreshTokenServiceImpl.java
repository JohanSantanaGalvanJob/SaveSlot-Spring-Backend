package com.gamelog.GameLog.Service;

import com.gamelog.GameLog.Entity.RefreshToken;
import com.gamelog.GameLog.Entity.User;
import com.gamelog.GameLog.Exception.InvalidCredentialsException;
import com.gamelog.GameLog.Repository.RefreshTokenRepository;
import com.gamelog.GameLog.Repository.UserRepository;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Base64;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    private final RefreshTokenRepository refreshTokenRepository;
    private final UserRepository userRepository;

    @Value("${security.jwt.refresh-ttl-seconds:604800}")
    private long refreshTokenTtlSeconds;

    public RefreshTokenServiceImpl(RefreshTokenRepository refreshTokenRepository, UserRepository userRepository) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.userRepository = userRepository;
    }

    @Override
    public RefreshToken create(User user) {
        String rawToken = generateRawToken();
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUser(user);
        refreshToken.setTokenHash(hashToken(rawToken));
        refreshToken.setExpiresAt(Instant.now().plus(refreshTokenTtlSeconds, ChronoUnit.SECONDS));
        refreshTokenRepository.save(refreshToken);
        refreshToken.setRawToken(rawToken);
        return refreshToken;
    }

    @Override
    @Transactional
    public User validateAndRotate(String rawToken) {
        RefreshToken storedToken = refreshTokenRepository.findByTokenHash(hashToken(rawToken))
                .orElseThrow(() -> new InvalidCredentialsException("Invalid refresh token"));

        if (storedToken.getRevokedAt() != null || storedToken.getExpiresAt().isBefore(Instant.now())) {
            throw new InvalidCredentialsException("Expired refresh token");
        }

        User user = userRepository.findById(storedToken.getUser().getUserId())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid refresh token"));

        storedToken.setRevokedAt(Instant.now());
        refreshTokenRepository.save(storedToken);
        return user;
    }

    @Override
    public void revoke(String rawToken) {
        refreshTokenRepository.findByTokenHash(hashToken(rawToken)).ifPresent(token -> {
            token.setRevokedAt(Instant.now());
            refreshTokenRepository.save(token);
        });
    }

    @Override
    public String generateRawToken() {
        byte[] bytes = new byte[64];
        SECURE_RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    @Override
    public String hashToken(String rawToken) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashed = digest.digest(rawToken.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            StringBuilder builder = new StringBuilder();
            for (byte b : hashed) {
                builder.append(String.format("%02x", b));
            }
            return builder.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 not available", e);
        }
    }

    @Override
    public Instant getExpiry(RefreshToken refreshToken) {
        return refreshToken.getExpiresAt();
    }
}
