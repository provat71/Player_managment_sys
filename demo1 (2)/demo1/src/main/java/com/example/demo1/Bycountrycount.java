package com.example.demo1;
import com.example.demo1.ipldatabase.Player;
import com.example.demo1.ipldatabase.operation;
import com.example.demo1.ipldatabase.player_manage;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Bycountrycount extends operation{

    public Button back;
    public TextArea display_count;


    public void initialize(){
        show();
    }
    public void back_click(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("player_searching_page.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        Stage stage = (Stage)back.getScene().getWindow();
        stage.setTitle("Player Searching Page");
        stage.setScene(scene);
        stage.show();
    }
    public void show(){
        HashMap<String ,Integer> valid_player= new HashMap<>();
        valid_player = country_Player_Count(player_manage.getList());
        if(valid_player.isEmpty()){
            display_count.setText("No Country and Players found");
        }else{
            StringBuilder s = new StringBuilder();
            for(Map.Entry<String, Integer> entry: valid_player.entrySet()){
                s.append(entry.getKey()+" : "+entry.getValue()+"\n");
            }
            String st  = new String(s);
          //  display_count.setEditable(false);
            display_count.setEditable(false);
            display_count.setText(st);
        }
    }
}
