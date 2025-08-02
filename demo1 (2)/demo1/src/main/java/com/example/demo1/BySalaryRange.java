package com.example.demo1;

import com.example.demo1.ipldatabase.Player;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import com.example.demo1.ipldatabase.validation;
import com.example.demo1.ipldatabase.operation;
import com.example.demo1.ipldatabase.player_manage;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BySalaryRange extends validation {
    public TextField High_sal;
    public TextField low_sal;
    public Button back;
    public Button search;
    public TextArea texT_found;
    public TextArea display;









    public void back_clicked(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("player_searching_page.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage)back.getScene().getWindow();
        stage.setTitle("Player Searching Option");
        stage.setScene(scene);
        stage.show();
    }

    public void Seach_salary(ActionEvent actionEvent) {

        String user_high = High_sal.getText();
        String user_low = low_sal.getText();
        if (isAllDigits(user_high) && isAllDigits(user_low)) {
            // texT_found.setText("player found");
            int max_sala = Integer.parseInt(user_high);
            int min_sala = Integer.parseInt(user_low);
            List<Player> valid_player = new ArrayList<>();
            operation search = new operation();
            System.out.println("processimh");

            valid_player = search.search_by_salary_range(player_manage.getList(), min_sala, max_sala);
            if (valid_player.isEmpty()) System.out.println("no players");
            for (Player player : valid_player) {
                System.out.println("Player: " + player.getName() + ", Salary: " + player.getWeeklySalary());
            }
            int i = 1;
            String num = "null";



            if (!valid_player.isEmpty()) {
                texT_found.setText(valid_player.size() + " players found in the salary range");
                texT_found.setEditable(false);
                StringBuilder result = new StringBuilder();
                for (Player player : valid_player) {
//                    result.append("Name: ").append(player.getName())
//                            .append(", Club: ").append(player.getClub())
//                            .append(", Salary: ").append(player.getWeeklySalary())
//                            .append("\n");

                    if (player.getNumber() == -1){
                        result.append("Player no.").append(i).append("\n").append("Name: ").append(player.getName()).append("\n").append("Country: ").append(player.getCountry()).append("\n").append("CLub Name: ").append(player.getClub()).append("\n").append("Height: ").append(player.getHeight()).append("\n").append("Age: ").append(player.getAge()).append("\n").append("Number: ").append(num).append("\n").append("Position: ").append(player.getPosition()).append("\n").append("Weekly Salary: ").append(player.getWeeklySalary())
                                .append("\n\n\n");

                    }else {
                        result.append("Player no.").append(i).append("\n").append("Name: ").append(player.getName()).append("\n").append("Country: ").append(player.getCountry()).append("\n").append("CLub Name: ").append(player.getClub()).append("\n").append("Height: ").append(player.getHeight()).append("\n").append("Age: ").append(player.getAge()).append("\n").append("Number: ").append(player.getNumber()).append("\n").append("Position: ").append(player.getPosition()).append("\n").append("Weekly Salary: ").append(player.getWeeklySalary())
                                .append("\n\n\n");
                    }
                    i++;
                }
                display.setText(result.toString());
                display.setEditable(false);


            } else {
                texT_found.setText("No players found in the range.");
                texT_found.setEditable(false);
                display.setText("");
                display.setEditable(false);
            }
        } else {
            texT_found.setText("Invalid input.Enter numeric value");
            texT_found.setEditable(false);
        }
    }
}
