package com.example.demo1;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import com.example.demo1.ipldatabase.operation;
import com.example.demo1.ipldatabase.Player;
import com.example.demo1.ipldatabase.player_manage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MaxHeight extends operation{
    public MenuButton club_list;
    public TextArea display;
    public Button back;
    List<Player> players = player_manage.getList();
    List<Player> max_height_player;


    public void initialize() {

        populateClubList();
    }

    private void populateClubList() {
        club_list.getItems().clear();

        List<Player> players = player_manage.getList();


        Set<String> clubs = new HashSet<>();


        for (Player player : players) {
            clubs.add(player.getClub());
        }


        for (String club : clubs) {
            System.out.println(club);


            MenuItem clubItem = new MenuItem(club);


            clubItem.setOnAction(actionEvent -> display_max_height(club));


            club_list.getItems().add(clubItem);
        }
    }

    public List<Player> identy_players_within_club(String clubname){
        List<Player> valid_menber =new ArrayList<>();

        for(Player a:players){
            if(a.getClub().equalsIgnoreCase(clubname)){
                valid_menber.add(a);

            }
        }
        return valid_menber;
    }

    private void display_max_height(String club) {
        operation search = new operation();
        List<Player> club_member = identy_players_within_club(club);
        if(!club_member.isEmpty()){
            max_height_player = search.search_by_maxheight(club_member);
            for(Player a: max_height_player){
                System.out.println(a);

            }
        }
        else{
            System.out.println(".....No such club found.........");
        }

        StringBuilder playerDetails = new StringBuilder();
        playerDetails.append("Player(s) with the highest age in ").append(club).append(":\n");
        for (Player player : max_height_player) {
            playerDetails.append("Name: ").append(player.getName())
                    .append(", Age: ").append(player.getHeight())
                    .append("\n");
        }

        if (playerDetails.length() > 0) {
            display.setText(playerDetails.toString());
        } else {
            display.setText("No players found for this club.");
        }

    }

    public void back_click(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("club_option_page.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage) back.getScene().getWindow();
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
