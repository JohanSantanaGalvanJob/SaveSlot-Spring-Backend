package com.gamelog.GameLog.Dto;

import java.util.List;

public class AuthResponseDto {
    private String accessToken;
    private String tokenType = "Bearer";
    private Integer userId;
    private String name;
    private String email;
    private List<GameSummaryDto> games;

    public AuthResponseDto() {
    }

    public AuthResponseDto(String accessToken, Integer userId, String name, String email, List<GameSummaryDto> games) {
        this.accessToken = accessToken;
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.games = games;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<GameSummaryDto> getGames() {
        return games;
    }

    public void setGames(List<GameSummaryDto> games) {
        this.games = games;
    }
}
