package com.example.demo1;

import com.example.demo1.ipldatabase.Player;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;
import com.example.demo1.ipldatabase.operation;
import com.example.demo1.ipldatabase.player_manage;

public class ByName extends operation{

    public Button back;
    public TextArea display;
    public TextField name;
    public Button search;

    public void searchClicked(ActionEvent actionEvent) {
        String pname = name.getText();
        Player ob = search_by_name(player_manage.getList(),pname);
        if(ob == null){
            display.setStyle("-fx-fill-solid: red");
            display.setText("Player not found");
        }else {
            if (ob.getNumber()== -1){
                String num = "null";

                StringBuilder s = new StringBuilder();
                s.append("Name: "+ob.getName()+"\n"+"Country: "+ob.getCountry()+"\n"+"Club Name: "+ob.getClub()+"\n"+"Age: "+ob.getAge()+"\n"+"Height: "+ob.getHeight()+"\n"+"Position: "+ob.getPosition()+"\n"+"Number: "+num+"\n"+"Weekly Salary: "+ob.getWeeklySalary()+"\n");
                String st = new String(s);
                display.setText(st);

            }else {
                StringBuilder s = new StringBuilder();
                s.append("Name: " + ob.getName() + "\n" + "Country: " + ob.getCountry() + "\n" + "Club Name: " + ob.getClub() + "\n" + "Age: " + ob.getAge() + "\n" + "Height: " + ob.getHeight() + "\n" + "Position: " + ob.getPosition() + "\n" + "Number: " + ob.getNumber() + "\n" + "Weekly Salary: " + ob.getWeeklySalary() + "\n");
                String st = new String(s);
                display.setText(st);
                display.setEditable(false);
            }
        }
    }

    public void BackPressed(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("player_searching_page.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage)back.getScene().getWindow();
        stage.setTitle("Player Searching Page");
        stage.setScene(scene);
        stage.show();
    }
}
