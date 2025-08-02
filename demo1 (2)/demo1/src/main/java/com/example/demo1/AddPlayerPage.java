package com.example.demo1;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import com.example.demo1.ipldatabase.operation;
import com.example.demo1.ipldatabase.Player;
import com.example.demo1.ipldatabase.player_manage;
import com.example.demo1.ipldatabase.validation;


import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AddPlayerPage {
    public TextField name;
    public TextField country;
    public TextField age;
    public TextField height;
    public TextField jersy_num;
    public TextField salary;
    public MenuButton club_list;
    public MenuButton position;
    public Button add_player;
    public Button back;

    private String selectedClub = "";
    private String selected_position = "";
    player_manage ob = new player_manage();
    List<Player> players = ob.getList();


    public void initialize() {
        populateClubList();
        populatepositionList();
    }

    private void populatepositionList() {
        position.getItems().clear();
        Set<String> positions = new HashSet<>();
        for (Player player : players) {
            positions.add(player.getPosition()); // Assuming `Player` has a `getCountry()` method.
        }

        for (String position_l : positions){
            System.out.println(position_l);
            MenuItem positio_item =new MenuItem(position_l);
            positio_item.setOnAction(actionEvent -> {
                selected_position = position_l;
                position.setText(position_l);

            });
            position.getItems().add(positio_item);
        }

    }

    private void populateClubList() {
        club_list.getItems().clear();
        Set<String> clubs = new HashSet<>();
        for (Player player : players) {
            clubs.add(player.getClub());
        }
        for (String club : clubs) {
            System.out.println(club); // Debugging output to verify the club names.

            // Create a MenuItem with the club name as its text.
            MenuItem clubItem = new MenuItem(club);
            clubItem.setOnAction(actionEvent -> {
                selectedClub = club;
                club_list.setText(club); // Update the MenuButton text with the selected club.
            });
            club_list.getItems().add(clubItem);
        }
    }







    public void add_clicked(ActionEvent actionEvent) throws Exception {
        String player_name = name.getText();
        operation search_add = new operation();
        if (search_add.search_by_name(players , player_name)!= null){
            showAlert(Alert.AlertType.ERROR, "ERROR", "Player " + player_name + " already in the database");

        }else {
            String player_country = country.getText();
            String player_age = age.getText();
            if (!validation.isAllDigits(player_age)){
                showAlert(Alert.AlertType.ERROR, "ERROR", "Add numeric Value ");
            }else {
                int player_agei = Integer.parseInt(player_age);
                String player_height = height.getText();
                if (!validation.isAllDigits(player_height)){
                    showAlert(Alert.AlertType.ERROR, "ERROR", "Add numeric Value ");


                }else {
                    int player_heighti =Integer.parseInt(player_height);

                    String jersy_n =jersy_num.getText();
                    int jersy_number;
                    if (jersy_n== null){
                      jersy_number = -1;

                    }else {
                        jersy_number = Integer.parseInt(jersy_n);
                    }

                    String weeksalar = salary.getText();
                    int weekly_salary = Integer.parseInt(weeksalar);

                    if (selected_position.isEmpty() && selectedClub.isEmpty()){
                        showAlert(Alert.AlertType.ERROR, "ERROR", "Add both club and position ");
                    }else {
                        players.add(new Player(player_name ,player_country,player_agei,player_heighti,selectedClub,selected_position,jersy_number,weekly_salary));

                        final String fname="D:/L1T2/cse 108/demo1 (2)/demo1/src/main/java/com/example/demo1/ipldatabase/players.txt";
                        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fname))) {
                            for (Player player : players) {
                                bw.write(String.join(",",
                                        player.getName(),
                                        player.getCountry(),
                                        String.valueOf(player.getAge()),
                                        String.valueOf(player.getHeight()),
                                        player.getClub(),
                                        player.getPosition(),
                                        String.valueOf(player.getNumber()),
                                        String.valueOf(player.getWeeklySalary())));
                                bw.newLine();
                            }
                        } catch (IOException e) {
                            System.out.println("Error saving players to file: " + e.getMessage());
                        }

                        ob.refresh();
                        showAlert(Alert.AlertType.INFORMATION, "Success", "Player " + player_name + " is added successfully");
                    }




                }
            }

        }


    }

    public void back_clicked(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("MainMenu.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage)back.getScene().getWindow();
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) throws  Exception{
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
