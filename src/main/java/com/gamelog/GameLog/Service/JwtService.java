package com.gamelog.GameLog.Service;

import com.gamelog.GameLog.Entity.User;
import io.jsonwebtoken.Claims;

public interface JwtService {
    String generateAccessToken(User user);
    Claims parseAndValidate(String token);
    String extractSubject(String token);
}
