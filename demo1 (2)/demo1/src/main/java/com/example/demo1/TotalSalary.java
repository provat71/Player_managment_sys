package com.example.demo1;

import com.example.demo1.ipldatabase.Player;
import com.example.demo1.ipldatabase.player_manage;
import com.example.demo1.ipldatabase.operation;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TotalSalary {
    public MenuButton club_list;
    public TextArea diplay;
    public Button back;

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



            clubItem.setOnAction(actionEvent -> display_total_salary(club));


            club_list.getItems().add(clubItem);
        }
    }



    List<Player> players = player_manage.getList();
    public List<Player> identy_players_within_club(String clubname){
        List<Player> valid_menber =new ArrayList<>();

        for(Player a:players){
            if(a.getClub().equalsIgnoreCase(clubname)){
                valid_menber.add(a);

            }
        }
        return valid_menber;
    }


    private void display_total_salary(String club){
        operation search = new operation();
        List<Player> club_member = identy_players_within_club(club);
        long total_salary = 0;
        if (!club_member.isEmpty()){
             total_salary = search.calculateTotalYearlySalary(club_member);

        }

        StringBuilder playerDetails = new StringBuilder();
        playerDetails.append("Total Salary of Club  ").append(club).append(":").append(total_salary).append("\n");
        diplay.setText(playerDetails.toString());



    }

    public void back_clicked(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("club_option_page.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage) back.getScene().getWindow();
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
