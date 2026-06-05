package com.gamelog.GameLog.Dto;

import java.util.Date;

public class GameRequestDto {
    private Integer gameId;
    private String gameTitle;
    private String hoursTaken;
    private float note;
    private Date finishedDate;
    private String imageUrl;
    private Integer userId;
    private Integer platformId;
    private Integer gameStateId;

    public GameRequestDto() {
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

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getPlatformId() {
        return platformId;
    }

    public void setPlatformId(Integer platformId) {
        this.platformId = platformId;
    }

    public Integer getGameStateId() {
        return gameStateId;
    }

    public void setGameStateId(Integer gameStateId) {
        this.gameStateId = gameStateId;
    }
}
