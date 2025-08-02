


package com.example.demo1;

import com.example.demo1.ipldatabase.Player;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;
import com.example.demo1.ipldatabase.player_manage;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class MaxSal {
    public MenuButton club_list;
    public TextArea display;
    public Button back;

    public void initialize() {
        // Ensure that this method is called when the FXML is loaded
        populateClubList();
    }

    private void populateClubList() {
//        club_list.getItems().clear();

        List<Player> players = player_manage.getList();


        Set<String> clubs = new HashSet<>();


        for (Player player : players) {
            clubs.add(player.getClub());
        }


        for (String club : clubs) {
            System.out.println(club);


            MenuItem clubItem = new MenuItem(club);


            clubItem.setOnAction(actionEvent -> displayHighestSalaryPlayer(club));  // Correctly capture the 'club' variable


            club_list.getItems().add(clubItem);
        }
    }

    private void displayHighestSalaryPlayer(String club) {
        // Fetch the list of players
        List<Player> players = player_manage.getList();
        StringBuilder playerDetails = new StringBuilder();

        // Filter players by the selected club
        List<Player> clubPlayers = players.stream()
                .filter(player -> player.getClub().equals(club))
                .collect(Collectors.toList());

        // Find the highest salary among the filtered players
        if (!clubPlayers.isEmpty()) {
            int maxSalary = clubPlayers.stream()
                    .mapToInt(Player::getWeeklySalary)
                    .max()
                    .orElse(0);

            // Get all players with the maximum salary
            List<Player> highestSalaryPlayers = clubPlayers.stream()
                    .filter(player -> player.getWeeklySalary() == maxSalary)
                    .collect(Collectors.toList());

            // Display the player(s) with the highest salary
            playerDetails.append("Player(s) with the highest salary in ").append(club).append(":\n");
            for (Player player : highestSalaryPlayers) {
                playerDetails.append("Name: ").append(player.getName())
                        .append(", Salary: ").append(player.getWeeklySalary())
                        .append("\n");
            }
        }

        // Show the player details in the TextArea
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
