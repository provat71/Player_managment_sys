package com.example.demo1;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class PlayerSearchingPage {
    public Button byname;
    public Button by_country_club;
    public Button by_position;
    public Button by_salary;
    public Button by_country_count;
    public Button back;

    public void by_name_page(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("byName.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage)byname.getScene().getWindow();
        stage.setTitle("Club searching option");
        stage.setScene(scene);
        stage.show();
    }

    public void club_country_search(ActionEvent actionEvent) throws IOException {
        //need to write this damn code later
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("by_position_real.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage)by_country_club.getScene().getWindow();
        stage.setTitle("Position searching option");
        stage.setScene(scene);
        stage.show();
    }

    public void by_postion_page(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("by_position.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage)by_position.getScene().getWindow();
        stage.setTitle("Position searching option");
        stage.setScene(scene);
        stage.show();
    }

    public void by_salary_page(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("by_salary_range.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage)by_salary.getScene().getWindow();
        stage.setTitle("Position searching option");
        stage.setScene(scene);
        stage.show();
    }

    public void by_country_page(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("bycountrycount.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage)by_country_count.getScene().getWindow();
        stage.setTitle("country searching option");
        stage.setScene(scene);
        stage.show();

    }

    public void back_clicked(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("MainMenu.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage)back.getScene().getWindow();
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();

    }
}
