package com.example.demo1.sever;

public class sell {
    private String selling_club;
    private String playername;
    private boolean correct;


//    public sell(String selling_club , String playername , boolean correct){
//        this.selling_club = selling_club;
//        this.playername = playername;
//        this.correct = correct;



    public sell(String sellingClub, String playerName, boolean correct) {
        this.selling_club = sellingClub;
        this.playername = playerName;
        this.correct = correct;
    }

    public String getSelling_club(){
        return selling_club;

    }

    public String getPlayerName() {
        return playername;
    }

    public boolean isCorrect() {
        return correct;
    }


}
