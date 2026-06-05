package com.gamelog.GameLog.Controller;

import com.gamelog.GameLog.Dto.AuthResponseDto;
import com.gamelog.GameLog.Dto.GameSummaryDto;
import com.gamelog.GameLog.Dto.LoginRequestDto;
import com.gamelog.GameLog.Dto.RegisterRequestDto;
import com.gamelog.GameLog.Entity.RefreshToken;
import com.gamelog.GameLog.Entity.User;
import com.gamelog.GameLog.Service.GameService;
import com.gamelog.GameLog.Service.JwtService;
import com.gamelog.GameLog.Service.RefreshTokenService;
import com.gamelog.GameLog.Service.UserService;
import java.util.List;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final GameService gameService;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;

    public AuthController(UserService userService, GameService gameService, JwtService jwtService, RefreshTokenService refreshTokenService) {
        this.userService = userService;
        this.gameService = gameService;
        this.jwtService = jwtService;
        this.refreshTokenService = refreshTokenService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDto> register(@RequestBody RegisterRequestDto request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        User savedUser = userService.save(user);
        return buildAuthResponse(savedUser, true);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@RequestBody LoginRequestDto request) {
        User user = userService.authenticate(request.getEmail(), request.getPassword());
        return buildAuthResponse(user, true);
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponseDto> refresh(@CookieValue(name = "refresh_token", required = false) String refreshToken) {
        if (refreshToken == null || refreshToken.isBlank()) {
            throw new com.gamelog.GameLog.Exception.InvalidCredentialsException("Missing refresh token");
        }

        User user = refreshTokenService.validateAndRotate(refreshToken);
        return buildAuthResponse(user, true);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@CookieValue(name = "refresh_token", required = false) String refreshToken) {
        if (refreshToken != null && !refreshToken.isBlank()) {
            refreshTokenService.revoke(refreshToken);
        }
        return ResponseEntity.noContent()
                .header(HttpHeaders.SET_COOKIE, buildRefreshCookie("", 0).toString())
                .build();
    }

    private ResponseEntity<AuthResponseDto> buildAuthResponse(User user, boolean attachRefreshCookie) {
        String accessToken = jwtService.generateAccessToken(user);
        List<GameSummaryDto> games = gameService.findByUserId(user.getUserId())
                .stream()
                .map(GameSummaryDto::fromEntity)
                .toList();

        AuthResponseDto response = new AuthResponseDto(accessToken, user.getUserId(), user.getName(), user.getEmail(), games);

        if (!attachRefreshCookie) {
            return ResponseEntity.ok(response);
        }

        RefreshToken refreshToken = refreshTokenService.create(user);
        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, buildRefreshCookie(refreshToken.getRawToken(), 7 * 24 * 60 * 60).toString())
                .body(response);
    }

    private ResponseCookie buildRefreshCookie(String value, long maxAgeSeconds) {
        return ResponseCookie.from("refresh_token", value)
                .httpOnly(true)
                .secure(false)
                .path("/api/auth")
                .sameSite("Strict")
                .maxAge(maxAgeSeconds)
                .build();
    }
}
