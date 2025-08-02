package com.example.demo1.requests;

import java.io.Serializable;

public class buyrequest implements Serializable {
    private String buyingClub;
    private String playerName;
    private boolean correct;

    public buyrequest(String buyingClub, String playerName, boolean correct) {
        this.buyingClub = buyingClub;
        this.playerName = playerName;
        this.correct = correct;
    }

    public String getBuyingClub() {
        return buyingClub;
    }

    public String getPlayerName() {
        return playerName;
    }

    public boolean isCorrect() {
        return correct;
    }
}

