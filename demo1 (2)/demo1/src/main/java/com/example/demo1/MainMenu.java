package com.example.demo1;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class MainMenu {

    //public Button byname;
    //public Button country_player;
    public Button seach_player_4option;
    public Button search_club_options;
    public Button Add_player;
    public Button Club_login;

//    public void bynameClicked(ActionEvent actionEvent) throws IOException {
//        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("byName.fxml"));
//        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
//        Stage stage = (Stage)byname.getScene().getWindow();
//        stage.setTitle("Hello!");
//        stage.setScene(scene);
//        stage.show();
//    }

//    public void country_player_clicked(ActionEvent actionEvent) throws IOException {
//        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("byCountrycount.fxml"));
//        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
//        Stage stage = (Stage)byname.getScene().getWindow();
//        stage.setTitle("Country count!");
//        stage.setScene(scene);
//        stage.show();
//    }

    public void go_to_search_option(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("player_searching_page.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage)seach_player_4option.getScene().getWindow();
        stage.setTitle("Player Searching page");
        stage.setScene(scene);
        stage.show();

    }

    public void go_to_search_club_page(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("club_option_page.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage)search_club_options.getScene().getWindow();
        stage.setTitle("Club searching option");
        stage.setScene(scene);
        stage.show();

    }

    public void Add_player_page(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("add_player_page.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage)Add_player.getScene().getWindow();
        stage.setTitle("Player Searching page");
        stage.setScene(scene);
        stage.show();

    }

    public void login_clicked(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("club_login.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage)Club_login.getScene().getWindow();
        stage.setTitle("Player Searching page");
        stage.setScene(scene);
        stage.show();
    }
}
