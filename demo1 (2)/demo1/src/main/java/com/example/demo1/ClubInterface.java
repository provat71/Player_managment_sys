package com.example.demo1;

import com.example.demo1.ipldatabase.Player;
import com.example.demo1.ipldatabase.operation;
import com.example.demo1.ipldatabase.player_manage;
import com.example.demo1.requests.NetworkUtil;
import com.example.demo1.requests.SellRequest;
import com.example.demo1.requests.buyrequest;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static com.example.demo1.sever.server.players;

public class ClubInterface {
    public Button show_layer;
    public Button add;
    public Button sell_player;
    public Button buy_player;
    public TextArea player;
    public MenuButton sell_able;
    public Button buy;
    public MenuButton buyable;
    public TextArea market_player;
    public Button show_market;
    String clubName = null;



    ObjectOutputStream oos;
    ObjectInputStream ois;


    List<Player> mar_player = new ArrayList<>();
    private String fname ="D:/L1T2/cse 108/demo1 (2)/demo1/src/main/java/com/example/demo1/market.txt";






    public void initialize() {
        clubName = NetworkUtil.getClubName();
        loadPlayers();
        populate_selllist();
        populate_buylist();

        oos = NetworkUtil.getOos();
        ois = NetworkUtil.getOis();

//        Platform.runLater(() -> {
//            if (show_layer != null && show_layer.getScene() != null) {
//                Stage stage = (Stage) show_layer.getScene().getWindow();
//                if (stage != null) {
//                    clubName = stage.getTitle();
//                    System.out.println(clubName);
//
//                }
//            }
//        });





    }

    public  void loadPlayers() {
        market_player.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(fname))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] details = line.split(",");
                if (details.length < 7)
                    continue;
                mar_player.add(new Player(
                        details[0],
                        details[1],
                        Integer.parseInt(details[2]),
                        Double.parseDouble(details[3]),
                        details[4],
                        details[5],
                        details[6].isEmpty() ? -1 : Integer.parseInt(details[6]),
                        Integer.parseInt(details[7])));
            }
        } catch (IOException e) {
            System.out.println("Error loading players from file: " + e.getMessage());
        }

    }




//    private void populate_buylist() {
//        System.out.println("doing buying list");
//        buyable.getItems().clear();
//        System.out.println("doing buying list 2");// Clear existing items
//        Set<String> buyable_player = new HashSet<>();
//
//        for (Player player : mar_player) {
//            buyable_player.add(player.getName());// Collect unique player names
//        }
//        System.out.println("doing buying list3");
//
//        for (String player_name : buyable_player) {
//            System.out.println(player_name); // Debugging output
//            MenuItem player_item = new MenuItem(player_name); // Create MenuItem
//            player_item.setOnAction(actionEvent -> {
//                System.out.println("Selected player: " + player_name);
//                buyable.setText(player_name); // Update MenuButton's label
//            });
//            buyable.getItems().add(player_item); // Add MenuItem to MenuButton
//        }
//    }
    String selected_player_for_buy = null;
    private void populate_buylist() {
        buyable.getItems().clear(); // Clear the menu before populating
        Set<String> buyable_player = new HashSet<>();

        // Collect players from the mar_player list
        for (Player player : mar_player) {
            buyable_player.add(player.getName());
        }

        // Create menu items for each buyable player
        for (String playerName : buyable_player) {
            System.out.println(playerName); // Debug output
            MenuItem player_item = new MenuItem(playerName); // Create MenuItem with the player's name
            player_item.setOnAction(actionEvent -> {
                selected_player_for_buy = playerName;
                System.out.println(selected_player_for_buy);
                System.out.println("Selected player: " + playerName); // Debug output for selection
                buyable.setText(playerName); // Update the MenuButton's label
            });
            buyable.getItems().add(player_item); // Add the MenuItem to the MenuButton
        }
    }




    private void populate_selllist() {
        player_manage ob = new player_manage();
    sell_able.getItems().clear(); // Clear the menu before populating
    Set<String> sellable_player = new HashSet<>();
    List<Player> assa = ob.getList();
    // Collect sellable players
    for (Player player : assa) {
        if (player.getClub().equalsIgnoreCase(clubName)) {
            sellable_player.add(player.getName());
        }
    }

    // Create menu items for each sellable player
    for (String playerName : sellable_player) {
        System.out.println(playerName);
        MenuItem player_item = new MenuItem(playerName); // Set text during creation
        player_item.setOnAction(actionEvent -> {
            System.out.println("Selected player: " + playerName);
            // Add any further actions here
            sell_able.setText(playerName);
        });
        sell_able.getItems().add(player_item); // Add the item to the menu
    }
}



    public void club_player_show(ActionEvent actionEvent) {
        operation search = new operation();

        player_manage ob = new player_manage();
        List<Player> assay = ob.getList();

        List<Player> valid_player = new ArrayList<>();
        valid_player = search.search_by_club(assay,clubName);

        player.setText("Selected Club: " + clubName);
        for(Player a: valid_player){
            System.out.println(a);

        }

        int i = 1;
        String num = "null";


        StringBuilder playerDetails = new StringBuilder();
        for (Player player : valid_player) {
//            playerDetails.append("Name: ").append(player.getName())
//                    .append(", Age: ").append(player.getAge())
//                    .append("\n");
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
            player.setText(playerDetails.toString());
            player.setEditable(false);
        } else {
            player.setText("No players found for this club.");
            player.setEditable(false);
        }

        populate_selllist();





    }

    public void add_clickded(ActionEvent actionEvent) {
    }

    public void sell_clicked(ActionEvent actionEvent)  throws  Exception {

        String playerName = sell_able.getText();
        SellRequest sellRequest = new SellRequest(clubName, playerName, false);
        oos.writeObject(sellRequest);
        oos.flush();

        SellRequest response = (SellRequest) ois.readObject();
        if(response.isValid()) {
            showAlert(Alert.AlertType.INFORMATION, "Success", "Player " + playerName + " sold successfully");
           sell_able.getItems().clear();
          // sell_able.setText(null);
           player_manage ob = new player_manage();
           ob.refresh();

           populate_selllist();
        }
        else {
            showAlert(Alert.AlertType.ERROR, "Error", "Player " + playerName + " couldn't be sold successfully");

        }

        sell_able.setText("Sell Player");


    }

    private void showAlert(Alert.AlertType alertType, String title, String message) throws  Exception{
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void buy_clicked(ActionEvent actionEvent) throws Exception {
        System.out.println("buy clicked");
        buyrequest buy_requ = new buyrequest(clubName , selected_player_for_buy , false);
        oos.writeObject(buy_requ);
        oos.flush();

        buyrequest response = (buyrequest) ois.readObject();
        if (response.isCorrect()){
            showAlert(Alert.AlertType.INFORMATION, "Success", "Player " + selected_player_for_buy + " boughht successfully");
            player_manage ob = new player_manage();
            ob.refresh();
            //showAlert(Alert.AlertType.INFORMATION , "success" ,"Player"+selected_player_for_buy+"bought success fully");
        }
        else {
            showAlert(Alert.AlertType.ERROR, "Error", "Player " + selected_player_for_buy + "couldn't be boughht");

        }

        buyable.setText("Buy Players");






    }

    public void show_market_clicked(ActionEvent actionEvent) {
       mar_player.clear();
        loadPlayers();
        for(Player a: mar_player){
            System.out.println(a);

        }

        int i = 1;
        String num = "null";

        StringBuilder playerDetails = new StringBuilder();
        for (Player player : mar_player) {
//            playerDetails.append("Name: ").append(player.getName())
//                    .append(", Age: ").append(player.getAge())
//                    .append("\n");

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
            market_player.setText(playerDetails.toString());
            market_player.setEditable(false);
        } else {
            market_player.setText("No players found for this club.");
            market_player.setEditable(false);
        }
        populate_buylist();
    }







}
