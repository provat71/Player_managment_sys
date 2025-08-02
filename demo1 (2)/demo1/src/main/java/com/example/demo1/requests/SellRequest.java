package com.example.demo1.requests;


import java.io.Serializable;

public class SellRequest implements Serializable {
    String clubName;
    String playerName;
    boolean valid;


    public  SellRequest (String clubName, String playerName, boolean valid) {
        this.clubName = clubName;
        this.playerName = playerName;
        this.valid = valid;
    }

    public String getClubName()  {
        return clubName;
    }

    public String getPlayerName() {
        return playerName;
    }

    public boolean isValid() {
        return valid;
    }
}