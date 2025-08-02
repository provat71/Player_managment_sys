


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

public class ByPosition {
    public MenuButton Country_list;
    public MenuButton club_list;
    public Button search;
    public Button back;
    public TextArea diplay;

    private String selectedCountry = "";
    private String selectedClub = "";

    player_manage ob = new player_manage();
    List<Player> players = ob.getList();

    public void initialize() {
        populateClubList();
        populateCountry();
    }

    private void populateCountry() {
        Country_list.getItems().clear();
        Set<String> countries = new HashSet<>();
        for (Player player : players) {
            countries.add(player.getCountry());
        }
        for (String country : countries) {
            System.out.println(country);


            MenuItem countryItem = new MenuItem(country);
            countryItem.setOnAction(actionEvent -> {
                selectedCountry = country;
                Country_list.setText(country);
            });
            Country_list.getItems().add(countryItem);
        }
    }

    private void populateClubList() {
        club_list.getItems().clear();
        Set<String> clubs = new HashSet<>();
        for (Player player : players) {
            clubs.add(player.getClub());
        }
        for (String club : clubs) {
            System.out.println(club);


            MenuItem clubItem = new MenuItem(club);
            clubItem.setOnAction(actionEvent -> {
                selectedClub = club;
                club_list.setText(club);
            });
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

    public void search_clicked(ActionEvent actionEvent) {
        if (!selectedCountry.isEmpty() && !selectedClub.isEmpty()) {
            // Implement logic to filter players based on selectedCountry and selectedClub.
            diplay.setText("Selected Country: " + selectedCountry + "\nSelected Club: " + selectedClub);
            operation search = new operation();


            List<Player> valid_player = new ArrayList<>();
            valid_player = search.search_by_country_club(players ,selectedCountry,selectedClub);
            for(Player a: valid_player){
                System.out.println(a);

            }

            int i = 1;
            String num = "null";
            StringBuilder playerDetails = new StringBuilder();
            playerDetails.append("Player(s) in ").append(selectedClub).append(selectedCountry).append(":\n");
            for (Player player : valid_player) {
//                playerDetails.append("Name: ").append(player.getName())
//                        .append(", Age: ").append(player.getAge())
//                        .append("\n");
                if (player.getNumber() == -1){
                    playerDetails.append("Player no.").append(i).append("\n").append("Name: ").append(player.getName()).append("\n").append("Country: ").append(player.getCountry()).append("\n").append("CLub Name: ").append(player.getClub()).append("\n").append("Height: ").append(player.getHeight()).append("\n").append("Age: ").append(player.getAge()).append("\n").append("Number: ").append(num).append("\n").append("Position: ").append(player.getPosition()).append("\n").append("Weekly Salary: ").append(player.getWeeklySalary())
                            .append("\n\n\n");

                }else {
                    playerDetails.append("Player no.").append(i).append("\n").append("Name: ").append(player.getName()).append("\n").append("Country: ").append(player.getCountry()).append("\n").append("CLub Name: ").append(player.getClub()).append("\n").append("Height: ").append(player.getHeight()).append("\n").append("Age: ").append(player.getAge()).append("\n").append("Number: ").append(player.getNumber()).append("\n").append("Position: ").append(player.getPosition()).append("\n").append("Weekly Salary: ").append(player.getWeeklySalary())
                            .append("\n\n\n");
                }
                i++;

            }

            if (playerDetails.length() > 0) {
                diplay.setText(playerDetails.toString());
            } else {
                diplay.setText("No players found for this club.");
            }

        } else {
            diplay.setText("Please select both a country and a club.");
        }
    }

    public void back_clicked(ActionEvent actionEvent) throws IOException {
        // Logic to navigate back to the previous screen.
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("player_searching_page.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage) back.getScene().getWindow();
        stage.setTitle("Player Searching Page");
        stage.setScene(scene);
        stage.show();
    }
}
