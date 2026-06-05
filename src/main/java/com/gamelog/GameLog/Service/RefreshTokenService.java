package com.gamelog.GameLog.Service;

import com.gamelog.GameLog.Entity.RefreshToken;
import com.gamelog.GameLog.Entity.User;
import java.time.Instant;

public interface RefreshTokenService {
    RefreshToken create(User user);
    User validateAndRotate(String rawToken);
    void revoke(String rawToken);
    String generateRawToken();
    String hashToken(String rawToken);
    Instant getExpiry(RefreshToken refreshToken);
}
