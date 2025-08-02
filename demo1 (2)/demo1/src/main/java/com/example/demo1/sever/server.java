package com.example.demo1.sever;



import com.example.demo1.ipldatabase.Player;
import com.example.demo1.ipldatabase.player_manage;
import com.example.demo1.requests.Login;
import com.example.demo1.requests.SellRequest;
import com.example.demo1.requests.buyrequest;

import java.io.*;
import java.net.*;
import java.util.*;
//import com.example.demo1.sever.sell;
import com.example.demo1.ipldatabase.operation;







@SuppressWarnings("unused")
public class server {

    private static final String fname="D:/L1T2/cse 108/demo1 (2)/demo1/src/main/java/com/example/demo1/ipldatabase/players.txt";
    static player_manage ob = new player_manage();
   // public static List<Player> players = ob.getList();
    public static List<Player> players = new ArrayList<>();









    static Map <String, String> passwords = new HashMap<>();

    private static final int PORT = 44444;

   // operation op = new operation();
    //Player player = op.search_by_name(player_manage.getList(), "Rohit Sharma");
//    server(){
//        super();
//        loadPasswords();
//
//    }


    public static void loadPlayers() {
        players.clear();
        if(players.isEmpty()){
            System.out.println("empty");
        }
        try (BufferedReader br = new BufferedReader(new FileReader(fname))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] details = line.split(",");
                if (details.length < 7)
                    continue;
                players.add(new Player(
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

    private static void loadPasswords() {
        String fname = "D:\\L1T2\\cse 108\\demo1 (2)\\demo1\\src\\main\\java\\com\\example\\demo1\\pass.txt";
        try (BufferedReader br = new BufferedReader(new FileReader(fname))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] details = line.split(",");
                if (details.length < 2)
                    continue;
                passwords.put(details[0], details[1]); // Corrected access
            }
        } catch (IOException e) {
            System.out.println("Error loading players from file: " + e.getMessage());
        }
        System.out.println(passwords);
    }


    public static void main(String[] args) {
        new server();
        loadPasswords();
        loadPlayers();


        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server started and waiting for client connections...");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected: " + clientSocket.getInetAddress());

                // Handle the client connection in a new thread
               new Thread(() -> handleClient(clientSocket)).start();
            }
        } catch (IOException e) {
            System.out.println("Error while starting server: " + e.getMessage());
        }

    }

    private static void handleClient(Socket clientSocket) {

        try (ObjectInputStream input = new ObjectInputStream(clientSocket.getInputStream());
             ObjectOutputStream oos = new ObjectOutputStream(clientSocket.getOutputStream())) {

            while (true) {
                Object receivedObject = input.readObject();
//                if (receivedObject instanceof sell){
//                    sell selel_request = (sell) receivedObject;
//                   String sell_club =selel_request.getSelling_club();
//
//
//                    boolean isvalid =  sell_player(selel_request.getSelling_club() , selel_request.getPlayerName());
//
//
//                }


                if(receivedObject instanceof Login) {
                    Login fromClient = (Login) receivedObject;
                    String clubName = fromClient.getClubName();
                    String password = fromClient.getPassword();

                    boolean isValid = canLogin(clubName, password);

                    oos.writeObject(new Login(clubName, password, isValid));
                    oos.flush();
                } else if(receivedObject instanceof SellRequest) {
                    SellRequest fromClient = (SellRequest) receivedObject;
                    String clubName = fromClient.getClubName();
                    String playerName = fromClient.getPlayerName();
                    
                    boolean isValid = canSell(clubName, playerName);
                    
                    oos.writeObject(new SellRequest(clubName, playerName, isValid));
                    oos.flush();
                    
                } else if (receivedObject instanceof buyrequest) {
                    System.out.println("received buying request");
                    buyrequest fromclient = (buyrequest) receivedObject;
                    String clubName = fromclient.getBuyingClub();
                    String player_name = fromclient.getPlayerName();

                    boolean isvalid = canbuy(clubName , player_name);
                    oos.writeObject(new buyrequest(clubName, player_name, isvalid));
                    oos.flush();


                }

            }

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error while handling client: " + e.getMessage());
        }
    }



    private static boolean canLogin(String clubName, String password) {

        for(String club: passwords.keySet()) {
            if(club.equalsIgnoreCase(clubName) && password.equals(passwords.get(club))) {
                return true;
            }
        }
        return false;
    }
    public static String marketFileName = "D:/L1T2/cse 108/demo1 (2)/demo1/src/main/java/com/example/demo1/market.txt";
    public static String playerFile = "D:/L1T2/cse 108/demo1 (2)/demo1/src/main/java/com/example/demo1/ipldatabase/players.txt";
//    private  static boolean canSell(String sell_club , String playerName) {
//        for(Player player : players) {
//            if(player.getName().equalsIgnoreCase(playerName) && !player.getClub().equals("null")) {
//                //player.setClub("null");
//               // player_manage ob = new player_manage();
//                //savePlayers();
//                //ob.save_Players(players);
//                //ob.refresh();
//
//                try (BufferedWriter writer = new BufferedWriter(new FileWriter(marketFileName, true))) {
//                    // Append player's information to market.txt
//                    writer.write(String.join(",",
//                            player.getName(),
//                            player.getCountry(),
//                            String.valueOf(player.getAge()),
//                            String.valueOf(player.getHeight()),
//                            player.getClub(),
//                            player.getPosition(),
//                            String.valueOf(player.getNumber()),
//                            String.valueOf(player.getWeeklySalary())));
//                    writer.newLine();
//                    System.out.println("Player added to the market.");
//                } catch (IOException e) {
//                    System.out.println("Error writing to market file: " + e.getMessage());
//                    // Indicate failure if an exception occurs
//                }
//
//
//                return true;
//            }
//        }
//        return false;
//    }

    private static boolean canSell(String sell_club, String playerName) {
        loadPlayers();
        System.out.println("reached cansell");
        System.out.println(playerName);
        // Check if the player exists in the players list and belongs to a club
        for (Player player : players) {
            if (player.getName().equalsIgnoreCase(playerName) && !player.getClub().equals("null")) {
                System.out.println("already found in the main list");
                // Check if the player is already in the marketplace
                try (BufferedReader reader = new BufferedReader(new FileReader(marketFileName))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        String[] details = line.split(",");
                        if (details.length > 0 && details[0].equalsIgnoreCase(playerName)) {
                            System.out.println("Player already exists in the market.");
                            return false; // Player already in the market
                        }
                    }
                } catch (IOException e) {
                    System.out.println("Error reading the market file: " + e.getMessage());
                    return false; // Indicate failure if an exception occurs
                }

                // Add player to the market if not already present
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(marketFileName, true))) {
                    writer.write(String.join(",",
                            player.getName(),
                            player.getCountry(),
                            String.valueOf(player.getAge()),
                            String.valueOf(player.getHeight()),
                            player.getClub(),
                            player.getPosition(),
                            String.valueOf(player.getNumber()),
                            String.valueOf(player.getWeeklySalary())));
                    writer.newLine();
                    System.out.println("Player added to the market.");
                } catch (IOException e) {
                    System.out.println("Error writing to market file: " + e.getMessage());
                    return false; // Indicate failure if an exception occurs
                }

                return true; // Successfully added to the market
            }
        }
        System.out.println("outing cansell cansell");
        return false;// Player not found in the list or belongs to no club

    }




    private static boolean canbuy(String clubName, String playerName) {
        loadPlayers();
       // String marketFile = "market.txt"; // Path to the market.txt file
        List<String> updatedPlayers = new ArrayList<>();
        List<String> updatedplayerlist = new ArrayList<>();

        boolean canBuy = false;
        String player_details_to_update = null;
//trying to delete from the market place and it successful..... but now i need to updatw the player.txt
        //
//        for (Player play:players){
//            if (play.getName().equalsIgnoreCase(playerName)){
//
//            }
//        }






        try (BufferedReader br = new BufferedReader(new FileReader(marketFileName))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] details = line.split(",");
                if (details.length < 7) {
                    continue; // Skip invalid lines
                }

                String name = details[0];       // Player name
                String club = details[4];      // Club name

                // Check if the player name matches and the club name doesn't match
                if (name.equalsIgnoreCase(playerName) && !club.equalsIgnoreCase(clubName)) {
                    canBuy = true; // Player can be bought
                    player_details_to_update = line;

                } else {
                    // Keep the player's details in the updated list
                    updatedPlayers.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading market file: " + e.getMessage());
            return false;
        }

        // Write the updated player list back to the market.txt file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(marketFileName))) {
            for (String playerDetails : updatedPlayers) {
                bw.write(playerDetails);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error writing to market file: " + e.getMessage());
            return false;
        }
//changing in the plyer.txt

        if (canBuy && player_details_to_update != null) {
            try (BufferedReader br = new BufferedReader(new FileReader(playerFile))) {
                String line;

                while ((line = br.readLine()) != null) {
                    String[] details = line.split(",");
                    if (details.length < 7) {
                        continue; // Skip invalid lines
                    }

                    String name = details[0]; // Player name

                    // Check if the player's name matches the target player
                    if (name.equalsIgnoreCase(playerName)) {

                        // Update the player's club name to the new club
                        String[] updatedDetails = player_details_to_update.split(",");
                        updatedDetails[4] = clubName; // Change the club name
                        updatedplayerlist.add(String.join(",", updatedDetails));
                    } else {
                        // Keep the player's details unchanged
                        updatedplayerlist.add(line);
                    }
                }
            } catch (IOException e) {
                System.out.println("Error reading player file: " + e.getMessage());
                return false;
            }

            // Write the updated player list back to the player.txt file
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(playerFile))) {
                for (String playerDetails : updatedplayerlist) {
                    bw.write(playerDetails);
                    bw.newLine();
                }
            } catch (IOException e) {
                System.out.println("Error writing to player file: " + e.getMessage());
                return false;
            }
        }





        return canBuy;
    }





}
