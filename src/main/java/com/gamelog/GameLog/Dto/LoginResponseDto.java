package com.gamelog.GameLog.Dto;

import java.util.List;

public class LoginResponseDto {
    private Integer userId;
    private String name;
    private String email;
    private List<GameSummaryDto> games;

    public LoginResponseDto() {
    }

    public LoginResponseDto(Integer userId, String name, String email, List<GameSummaryDto> games) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.games = games;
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
