package com.example.demo1;

import com.example.demo1.ipldatabase.Player;
import com.example.demo1.ipldatabase.player_manage;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import com.example.demo1.ipldatabase.player_manage;
import com.example.demo1.ipldatabase.Player;
import com.example.demo1.ipldatabase.operation;
import javafx.stage.Stage;


import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ByPositionReal {
    public MenuButton position_list;
    public TextArea display;
    public Button search;
    public Button back;
    private String selected_position;


    List<Player> players = player_manage.getList();

    public void initialize() {
        populatepositionList();

    }

    private void populatepositionList() {
        position_list.getItems().clear();
        Set<String> positions = new HashSet<>();
        for (Player player : players) {
            positions.add(player.getPosition());
        }
        for (String position : positions){
            System.out.println(position);
            MenuItem positio_item =new MenuItem(position);
            positio_item.setOnAction(actionEvent -> {
                selected_position = position;
                position_list.setText(position);

            });
            position_list.getItems().add(positio_item);
        }

    }

    public void search_clicked(ActionEvent actionEvent) {
        if (!selected_position.isEmpty()){
            display.setText("Selected position"+selected_position+"\n");
            operation search =new operation();
            List<Player> valid_player = search.search_by_position(players ,selected_position);
            for(Player a: valid_player){
                System.out.println(a);

            }
            if (!valid_player.isEmpty()){
                int i = 1;
                String num = "null";


                StringBuilder playerDetails = new StringBuilder();
                playerDetails.append("Player(s) in ").append(selected_position).append(":\n");
                for (Player player : valid_player) {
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
                    display.setText(playerDetails.toString());
                } else {
                    display.setText("No players found for this club.");
                }

            }else {
                display.setText("no player for this position");
            }

        }else{
            display.setText("Please select a position");
        }
    }

    public void back_pressed(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("player_searching_page.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage) back.getScene().getWindow();
        stage.setTitle("Player Searching Page");
        stage.setScene(scene);
        stage.show();
    }
}
