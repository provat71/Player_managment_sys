package com.example.demo1.ipldatabase;
import java.io.*;
import java.util.*;


public class player_manage {
    private  final String fname="D:/L1T2/cse 108/demo1 (2)/demo1/src/main/java/com/example/demo1/ipldatabase/players.txt";
    //private static HashMap<String,List<Player>> position_map = new HashMap<>();
    private static HashMap<String, List<Player>> position_map = new HashMap<>();
    protected static List<Player> players = new ArrayList<>();

    public player_manage(){
        loadPlayers();
//        createPositionMap();
    }

    public void refresh() {
        loadPlayers();
    }

    public void saveP_layers() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fname))) {
            for (Player player : players) {
                bw.write(player.getName() + "," + player.getCountry() + "," + player.getAge() + ","
                        + player.getHeight() + "," + player.getClub() + "," + player.getPosition() + ","
                        + (player.getNumber() == -1 ? -1 : player.getNumber()) + ","
                        + player.getWeeklySalary());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file: " + e.getMessage());
        }
    }

    public static List<Player> getList(){
        return players;
    }
    public  void loadPlayers() {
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


    public static List<String> getAllCountries(List<Player> players) {
        Set<String> countrySet = new HashSet<>();
        for (Player player : players) {
            countrySet.add(player.getCountry());
        }
        return new ArrayList<>(countrySet); // Convert Set to List for easier handling
    }

    public static List<String> getAllClubs(List<Player> players) {
        Set<String> clubSet = new HashSet<>();
        for (Player player : players) {
            clubSet.add(player.getCountry());
        }
        return new ArrayList<>(clubSet); // Convert Set to List for easier handling
    }



    private void createPositionMap() {
        position_map.clear(); // Clear the map in case it was already populated

        for (Player player : players) {
            String position = player.getPosition();

            // If the position is not already a key, add it with a new list
            position_map.putIfAbsent(position, new ArrayList<>());

            // Add the player to the list corresponding to the position
            position_map.get(position).add(player);
        }

        System.out.println("Position map has been created successfully.");
    }


    public static HashMap<String, List<Player>> getPositionmap() {
       // return positionmap;
        return position_map;
    }
    
    public  void search_players(){
        Scanner scan = new Scanner(System.in);
        while(true){
            System.out.println("\nPlayer Searching Options:");
            System.out.println("(1) By Player Name");
            System.out.println("(2) By Club and Country");
            System.out.println("(3) By Position");
            System.out.println("(4) By Salary Range");
            System.out.println("(5) Country-wise Player Count");
            System.out.println("(6) Back to Main Menu");
            System.out.println("");

            System.out.print("Choose an option:");
            String choice = scan.nextLine();
           // scan.nextLine();
            while (!validation.isAllDigits(choice)) {
                System.out.print("Enter valid option: ");
                choice = scan.nextLine();
                //scan.nextLine();
            }

            int op=Integer.parseInt(choice);

            operation search  =new operation();
            switch (op) {
               case 1->{
                System.out.print("Enter Player name: ");
                String n = scan.nextLine();
                if(search.search_by_name(players, n)!=null){
                    System.out.println("............Player found.............");
                   // System.out.println(search.search_by_name(players, n));
                   Player a=search.search_by_name(players, n);
                   a.display();
                }
                else{
                    System.out.println("No player with this name");

                }
                break;
               }
               case 2 ->{
                System.out.print("enter Country name: ");
                //need to add a checking func
                String country = scan.nextLine();
                System.out.print("Enter club name(any): ");
                String club = scan.nextLine();
                System.out.println(country);
                System.out.println(club);

                List<Player>valid_players = new ArrayList<>();
                valid_players = search.search_by_country_club(players, country, club);
                int i =0;
                if(valid_players.isEmpty()) {
                    System.out.println("no such player is found");
                }
                else{
                    for(Player a:valid_players){
                        System.out.println();
                        System.out.println();
                        System.out.println("........player no."+i+".........");
                        System.out.println(a);
                        i++;
                    }
                }
                
                break;
               }
               case 3 ->{
               System.out.print("Enter position: ");
               String pos = scan.nextLine();
               List<Player> valid_Players_pos = new ArrayList<>();
               valid_Players_pos = search.search_by_position(players, pos);
                int i = 1;
               if (valid_Players_pos.isEmpty()) {
                System.out.println("no such player with this position "+pos+"....");
               }
               else{
                for(Player a:valid_Players_pos){
                    System.out.println();
                    System.out.println();
                    System.out.println(".......Player no."+i+"...........");
                    System.out.println(a);
                    i++;
                }
               }
               break;
            }
            case 4 ->{
                System.out.println("minimumm salary");
                //int min_sal = scan.nextInt();
                String min_sal=scan.nextLine();
                while (!validation.isAllDigits(min_sal)) {
                    System.out.print("\nEnter valid command: ");
                    min_sal =scan.nextLine();
                    
                }
                int min_sala = Integer.parseInt(min_sal);

                System.out.println("Enter maximum salary");
                //int max_sal = scan.nextInt();
                String max_sal=scan.nextLine();
                while (!validation.isAllDigits(max_sal)) {
                    System.out.print("\nEnter valid command: ");
                    max_sal =scan.nextLine();
                    
                }
                int max_sala = Integer.parseInt(max_sal);
                List<Player> valid_range = new ArrayList<>();
                valid_range = search.search_by_salary_range(players, min_sala, max_sala);
                int i=0;
                if(valid_range.isEmpty()){
                    System.out.println("no players with this salary range");

                }
                else{
                    for(Player a:valid_range){
                        System.out.println();
                        System.out.println();
                        System.out.println(".........player no."+i+".............");

                        System.out.println(a);
                        i++;
                    }

                }
                break;
            }

            case 5->{
                
                HashMap<String, Integer> map = new HashMap<>();
                map = search.country_Player_Count(players);
                System.out.println(map);
            }
            case 6->{
                return;
            }

            }



        }

    }

    public List<Player> identy_players_within_club(String clubname){
        List<Player> valid_menber =new ArrayList<>();

        for(Player a:players){
            if(a.getClub().equalsIgnoreCase(clubname)){
                valid_menber.add(a);
            }
        }
        return valid_menber;
    }


    public void searchClubs() {
        Scanner scn = new Scanner(System.in);
        while(true){
            System.out.println("\nClub Searching Options:");
            System.out.println("(1) Player or Players with the maximum salary of a club");
            System.out.println("(2) Player(s) with the maximum age of a club");
            System.out.println("(3) Player(s) with the maximum height of a club");
            System.out.println("(4) Total yearly salary of a club");
            System.out.println("(5) Back to Main Menu");
           // System.out.println("(6)positions count of a club");
            System.out.print("Enter your choice: ");
            // int choice = scn.nextInt();
            // scn.nextLine();
            String choice = scn.nextLine();
            while (!validation.isAllDigits(choice)) {
                System.out.print("Enter valid option: ");
                choice = scn.nextLine();
                //scan.nextLine();
            }
            int c = Integer.parseInt(choice);

           // int op=Integer.parseInt(choice);

            

            operation search = new operation();
            switch(c){
                case 1->{
                    System.out.println("Enter Club Name:");
                    String club_name = scn.nextLine();

                    List<Player> club_member = new ArrayList<>();
                    for(Player a:players){
                        if(a.getClub().equalsIgnoreCase(club_name)){
                            club_member.add(a);

                        }
                    }

                    if(!club_member.isEmpty()){
                    List<Player> max_salary_players = search.search_by_max_salary(club_member);
                    int i = 1;
                    for(Player a: max_salary_players){
                        System.out.println(".........player with maximum salary."+i+"...........");
                        System.out.println(a);

                    }
                }
                else{
                    System.out.println("no such club found");

                    
                }
                    break;


                }

                case 2->{
                    System.out.println("Enter Club Name:");
                    String club_name = scn.nextLine();
                    List<Player> club_member = identy_players_within_club(club_name);
                    if(!club_member.isEmpty()){
                    List<Player> max_age_player = search.search_by_max_age(club_member);
                        for(Player a: max_age_player){
                            System.out.println(a);

                        }
                     }
                     else{
                        System.out.println(".....No such club found.........");
                     }
                    break;

                }

                case 3->{
                    System.out.print("Enter Club Name: ");
                    String clubName = scn.nextLine();
                    List<Player> club_mem = identy_players_within_club(clubName);
                  //  List<Player> max-height = search.search_by_maxheight(club_mem)
                    List<Player> max_height = search.search_by_maxheight(club_mem);
                

                    for(Player a: max_height){
                        System.out.println();
                        System.out.println("...........Player with maximum height .........");
                        //System.in(a);
                        System.out.println(a);
                        
                    }
                    break;
                }

                case 4->{

                    System.out.print("Enter Club Name: ");
                    String clubName = scn.nextLine();
                    List<Player> club_mem = identy_players_within_club(clubName);
                    long total_sal = search.calculateTotalYearlySalary(club_mem);
                    System.out.println("total salary of the club: "+total_sal);
                    break;

                }
                case 5->{
                    return;
                }
                
                default ->{
                    System.out.println("invalid choice");
                }

            }

        }

    }

    public void add_player(){
        //need to do the capital format
        operation search_add = new operation();

        Scanner scn = new Scanner(System.in);
        System.out.println("enter player detail");

        System.out.print("name:");
        String name = scn.nextLine();
        if(search_add.search_by_name(players, name)!= null){
            System.out.println("Pplayer already in the database");
            return;
        }

        System.out.print("Country: ");
        String country = scn.nextLine();

        System.out.print("Age: ");
        int age = scn.nextInt();

        System.out.print("Height (in meters): ");
        double height = scn.nextDouble();
        scn.nextLine(); // Consume newline

        System.out.print("Club: ");
        String club = scn.nextLine();

        System.out.print("Position (Batsman/Bowler/Wicketkeeper/Allrounder): ");
        String position = scn.nextLine();

        System.out.print("Jersey Number: ");
        int number;
        
        while(true){
            String temp=scn.nextLine();
            if(temp.equals("")){
                number=-1;
                break;
            }
            
                try{
                    number=Integer.parseInt(temp);
                }
                catch (Exception e) {
                    System.out.println("Invalid Input, Try again..");
                    continue;
                }
                break;
            
            
        }
        
        //int number = scn.nextInt();

        System.out.print("Weekly Salary: ");
        int weeklySalary = scn.nextInt();

        players.add(new Player(name, country, age, height, club, position, number, weeklySalary));
        System.out.println("Player added successfully.");





    }

    public void savePlayers() {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fname))) {
            for (Player player : players) {
                bw.write(String.join(",",
                        player.name,
                        player.country,
                        String.valueOf(player.age),
                        String.valueOf(player.height),
                        player.club,
                        player.position,
                        String.valueOf(player.number),
                        String.valueOf(player.weeklySalary)));
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving players to file: " + e.getMessage());
        }
    }

//    public void savePlayers(List<Player> edited_player) {
//        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fname, false))) { // Overwrite mode
//            for (Player player : edited_player) {
//                bw.write(String.join(",",
//                        player.name,
//                        player.country,
//                        String.valueOf(player.age),
//                        String.valueOf(player.height),
//                        player.club,
//                        player.position,
//                        String.valueOf(player.number),
//                        String.valueOf(player.weeklySalary)));
//                bw.newLine();
//            }
//        } catch (IOException e) {
//            System.out.println("Error saving players to file: " + e.getMessage());
//        }
//    }

    public void save_Players(List<Player> edit) {
        // Clear the file's existing content by overwriting it with an empty string
        try (BufferedWriter clearWriter = new BufferedWriter(new FileWriter(fname, false))) {
            clearWriter.write(""); // Clear existing content
            clearWriter.flush();
            System.out.println("cleared");
        } catch (IOException e) {
            System.out.println("Error clearing the file: " + e.getMessage());
            return; // Exit if unable to clear the file
        }

        // Write updated content to the file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fname, false))) {
            for (Player player : edit) {
                bw.write(String.join(",",
                        player.name,
                        player.country,
                        String.valueOf(player.age),
                        String.valueOf(player.height),
                        player.club,
                        player.position,
                        String.valueOf(player.number),
                        String.valueOf(player.weeklySalary)));
                bw.newLine();
            }
            System.out.println("saved new");
        } catch (IOException e) {
            System.out.println("Error saving players to file: " + e.getMessage());
        }
    }




//    public void mainMenu(){
//        Scanner scn = new Scanner(System.in);
//        while(true){
//            System.out.println("Main menu:");
//            System.out.println("1.search player");
//            System.out.println("2. Search Clubs");
//            System.out.println("3. Add Player");
//            System.out.println("4. Exit System");
//
//            System.out.print("Choose an option:");
//            String choice=scn.nextLine() ;
//            while (!validation.isAllDigits(choice)) {
//                System.out.print("invalid input , Enter again:");
//                choice = scn.nextLine();
//
//            }
//
//
//
//            int command = Integer.parseInt(choice);
//            switch (command) {
//                case 1 -> search_players();
//                case 2 -> searchClubs();
//                case 3 -> add_player();
//                case 4 -> {
//                    savePlayers();
//                    System.out.println("Exiting system...");
//                    return;
//                }
//                default -> System.out.println("Invalid option. Please try again.");
//            }
//
//        }
//    }
}