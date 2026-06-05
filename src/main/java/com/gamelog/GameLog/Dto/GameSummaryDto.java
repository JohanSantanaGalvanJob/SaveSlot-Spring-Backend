package com.gamelog.GameLog.Dto;

import com.gamelog.GameLog.Entity.Game;
import java.util.Date;

public class GameSummaryDto {
    private Integer gameId;
    private String gameTitle;
    private String hoursTaken;
    private float note;
    private Date finishedDate;
    private String imageUrl;
    private Integer platformId;
    private String platformName;
    private Integer gameStateId;
    private String gameStateName;

    public GameSummaryDto() {
    }

    public static GameSummaryDto fromEntity(Game game) {
        GameSummaryDto dto = new GameSummaryDto();
        dto.setGameId(game.getGameId());
        dto.setGameTitle(game.getGameTitle());
        dto.setHoursTaken(game.getHoursTaken());
        dto.setNote(game.getNote());
        dto.setFinishedDate(game.getFinishedDate());
        dto.setImageUrl(game.getImageUrl());
        if (game.getPlatform() != null) {
            dto.setPlatformId(game.getPlatform().getPlatformId());
            dto.setPlatformName(game.getPlatform().getPlatformName());
        }
        if (game.getGameState() != null) {
            dto.setGameStateId(game.getGameState().getGameStateId());
            dto.setGameStateName(game.getGameState().getGameStateName());
        }
        return dto;
    }

    public Integer getGameId() {
        return gameId;
    }

    public void setGameId(Integer gameId) {
        this.gameId = gameId;
    }

    public String getGameTitle() {
        return gameTitle;
    }

    public void setGameTitle(String gameTitle) {
        this.gameTitle = gameTitle;
    }

    public String getHoursTaken() {
        return hoursTaken;
    }

    public void setHoursTaken(String hoursTaken) {
        this.hoursTaken = hoursTaken;
    }

    public float getNote() {
        return note;
    }

    public void setNote(float note) {
        this.note = note;
    }

    public Date getFinishedDate() {
        return finishedDate;
    }

    public void setFinishedDate(Date finishedDate) {
        this.finishedDate = finishedDate;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Integer getPlatformId() {
        return platformId;
    }

    public void setPlatformId(Integer platformId) {
        this.platformId = platformId;
    }

    public String getPlatformName() {
        return platformName;
    }

    public void setPlatformName(String platformName) {
        this.platformName = platformName;
    }

    public Integer getGameStateId() {
        return gameStateId;
    }

    public void setGameStateId(Integer gameStateId) {
        this.gameStateId = gameStateId;
    }

    public String getGameStateName() {
        return gameStateName;
    }

    public void setGameStateName(String gameStateName) {
        this.gameStateName = gameStateName;
    }
}
