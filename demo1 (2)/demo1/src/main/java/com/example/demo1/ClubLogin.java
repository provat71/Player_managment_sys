package com.example.demo1;
import com.example.demo1.ipldatabase.Player;
import com.example.demo1.ipldatabase.player_manage;
import com.example.demo1.ipldatabase.operation;

import com.example.demo1.requests.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;
import java.net.Socket;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;


@SuppressWarnings("unused")
public class ClubLogin {
    public MenuButton club_list;

    Socket socket;
    ObjectOutputStream oos;
    ObjectInputStream ois;


    void connectServer() {
        NetworkUtil networkUtil = new NetworkUtil();
        socket = NetworkUtil.getSocket();
        oos = NetworkUtil.getOos();
        ois = NetworkUtil.getOis();
    }



    
    public Button enter;
    public Button back;
    public Button test;
    public PasswordField pass;
    String club_name;

    public void initialize() {
        populateClubList();
        connectServer();
    }

    private void populateClubList() {
        player_manage ob = new player_manage();
        List<Player> players = ob.getList();


        Set<String> clubs = new HashSet<>();


        for (Player player : players) {
            clubs.add(player.getClub());
        }


        for (String club : clubs) {
//            System.out.println(club);


            MenuItem clubItem = new MenuItem(club);


           clubItem.setOnAction(actionEvent ->{
               club_name = clubItem.getText();
               club_list.setText(clubItem.getText());
           } );  // Correctly capture the 'club' variabl
            // Add the MenuItem to the MenuButton
            club_list.getItems().add(clubItem);
        }
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) throws  Exception{
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void enter_clicked(ActionEvent actionEvent) throws Exception {
        String password = pass.getText();

        if (!password.isEmpty() && !club_name.isEmpty()){
//            boolean valid = CAuthorization(club_name , password);
            Login newLogin = new Login(club_name, password, false);
            oos.writeObject(newLogin);
            oos.flush();

            Login response = (Login) ois.readObject();
            boolean valid = response.isValid();

            NetworkUtil.setClubName(response.getClubName());

            System.out.println(response.getClubName() + "  ** " + response.getPassword());
            if (valid) {
                FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("club_interface.fxml"));
                Scene scene = new Scene(fxmlLoader.load(), 600, 400);
               // Stage stage = (Stage)enter.getScene().getWindow();
                Stage stage =new Stage();
                stage.setTitle(club_name);
                stage.setScene(scene);
                stage.show();
            }
            else {
                showAlert(Alert.AlertType.ERROR, "Error", "Please enter correct password.");
                System.out.println("invalid password   try again");
            }

        }
        else {
            System.out.println("enter every box");
            showAlert(Alert.AlertType.ERROR, "Error", "Select a Club name");

        }
    }

    public static boolean CMauthorization(String cname, String pass){
        try {
            File file = new File("D:/L1T2/cse 108/demo1 (2)/demo1/src/main/java/com/example/demo1/pass.txt");
            Scanner in = new Scanner(file);
            while (in.hasNextLine()) {
                String m = in.nextLine().trim();
                String[] parts = m.split(",");
                if(parts[0].equalsIgnoreCase(cname) && parts[1].equals(pass)){
                    return true;
                }
            }
            in.close();
        } catch (FileNotFoundException e) {
            return false;
        }
        return false;
    }

    public void back_clicked(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("MainMenu.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage)back.getScene().getWindow();
        stage.setTitle("Player Searching page");
        stage.setScene(scene);
        stage.show();
    }

    public void test_clicked(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("club_interface.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage)test.getScene().getWindow();
        stage.setTitle("Player Searching page");
        stage.setScene(scene);
        stage.show();
    }




}
