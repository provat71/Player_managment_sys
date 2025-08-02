package com.example.demo1.ipldatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class operation {
     public Player search_by_name(List<Player> players,String name){
        for(Player x: players){
            if(x.getName().trim().equalsIgnoreCase(name.trim())){
                return x;
            }
        }
        return null;
    }
    public List<Player> search_by_country_club(List<Player>players , String country , String club){
        List<Player> valid_member = new ArrayList<>();

            for(Player a: players ){
                if(a.getCountry().equalsIgnoreCase(country)){
                    if(club.equalsIgnoreCase("any")||a.getClub().equalsIgnoreCase(club)){
                        valid_member.add(a);
    
                    }
                }
                
            }
        return  valid_member;

    }
    public List<Player> search_by_club(List<Player>players , String club){
        List<Player> valid_member = new ArrayList<>();

        for(Player a: players ){

                if(club.equalsIgnoreCase("any")||a.getClub().equalsIgnoreCase(club)){
                    valid_member.add(a);

                }


        }
        return  valid_member;

    }

    public List<Player> search_by_position(List<Player>players, String pos){
        List<Player> Valid_pos = new ArrayList<>();

        for(Player a:players){
            if(a.getPosition().equalsIgnoreCase(pos)) Valid_pos.add(a);

        }

        return Valid_pos;

    }

    public List<Player> search_by_salary_range(List<Player>players , int min , int max){
        List<Player> valid_range = new ArrayList<>();
        for(Player a:players){
            if (a.getWeeklySalary()>=min && a.getWeeklySalary()<=max) {
                valid_range.add(a);      
            }
        }
        return valid_range;

    }

    public List<Player> search_by_max_salary(List<Player>players){
        List<Player> valid_maeber = new ArrayList<>();

        int max_salary = 0;

        for(Player a : players){
            if(a.getWeeklySalary()>max_salary){
                max_salary = a.getWeeklySalary();
                valid_maeber.clear();
                valid_maeber.add(a);

            }
            else if(a.getWeeklySalary()== max_salary){
                valid_maeber.add(a);

            }
        }

        return valid_maeber;
    }

    public List<Player> search_by_max_age(List<Player>players){
        List<Player> valid_member = new ArrayList<>();
        int max_age = 0;
        for(Player a: players){
            if(a.getAge()>max_age){
                valid_member.clear();
                valid_member.add(a);
                max_age = a.getAge();

            }
            else if(a.getAge()== max_age) valid_member.add(a);

        }

        return valid_member;
    }


    public List<Player> search_by_maxheight(List<Player> players){
        List<Player> valid_mem = new ArrayList<>();
        double maxheight = 0;

        for(Player a:players){
            if(a.getHeight()> maxheight){
                valid_mem.clear();
                valid_mem.add(a);
                maxheight = a.getHeight();

            }else if(a.getHeight() == maxheight){
                valid_mem.add(a);

            }

        }
        return  valid_mem;
    }
    
    public long  calculateTotalYearlySalary(List<Player> players) {
        long  totalSalary = 0;
        for (Player player : players) {
            totalSalary += (long)player.getWeeklySalary() * (long)52; 
        }
        return totalSalary;
    }

     public HashMap<String,Integer> country_Player_Count(List<Player> players){
        HashMap<String,Integer> temp = new HashMap<>();
        for(Player a:players){
            String country = a.getCountry();
            temp.put(country, temp.getOrDefault(country, 0) + 1);
        }
        return temp;
    }
    






    public void remove_player(List<Player> players) {
    Scanner scn = new Scanner(System.in);
    System.out.println("Enter the name of the player to remove:");
    String name = scn.nextLine();
    
    // Find the player to remove
    Player playerToRemove = null;
    for (Player player : players) {
        if (player.name.equalsIgnoreCase(name)) {
            playerToRemove = player;
            break;
        }
    }

    if (playerToRemove == null) {
        System.out.println("No player with the name \"" + name + "\" found.");
        return;
    }

    // Remove the player from the list
    players.remove(playerToRemove);
    System.out.println("Player \"" + name + "\" removed successfully.");

    // Save updated players list to the file
    //player_manage.savePlayers();
}

// public void edit_player() {
//     Scanner scn = new Scanner(System.in);
//     System.out.println("Enter the name of the player to edit:");
//     String name = scn.nextLine();

//     // Find the player to edit
//     Player playerToEdit = null;
//     for (Player player : players) {
//         if (player.name.equalsIgnoreCase(name)) {
//             playerToEdit = player;
//             break;
//         }
//     }

//     if (playerToEdit == null) {
//         System.out.println("No player with the name \"" + name + "\" found.");
//         return;
//     }

//     System.out.println("Editing Player: " + playerToEdit.name);
//     System.out.println("Leave field empty to keep current value.");

//     System.out.print("Enter new Country (" + playerToEdit.country + "): ");
//     String country = scn.nextLine();
//     if (!country.isEmpty()) {
//         playerToEdit.country = country;
//     }

//     System.out.print("Enter new Age (" + playerToEdit.age + "): ");
//     String ageInput = scn.nextLine();
//     if (!ageInput.isEmpty()) {
//         try {
//             playerToEdit.age = Integer.parseInt(ageInput);
//         } catch (NumberFormatException e) {
//             System.out.println("Invalid input for age. Keeping current value.");
//         }
//     }

//     System.out.print("Enter new Height (" + playerToEdit.height + " meters): ");
//     String heightInput = scn.nextLine();
//     if (!heightInput.isEmpty()) {
//         try {
//             playerToEdit.height = Double.parseDouble(heightInput);
//         } catch (NumberFormatException e) {
//             System.out.println("Invalid input for height. Keeping current value.");
//         }
//     }

//     System.out.print("Enter new Club (" + playerToEdit.club + "): ");
//     String club = scn.nextLine();
//     if (!club.isEmpty()) {
//         playerToEdit.club = club;
//     }

//     System.out.print("Enter new Position (" + playerToEdit.position + "): ");
//     String position = scn.nextLine();
//     if (!position.isEmpty()) {
//         playerToEdit.position = position;
//     }

//     System.out.print("Enter new Jersey Number (" + (playerToEdit.number == -1 ? "None" : playerToEdit.number) + "): ");
//     String numberInput = scn.nextLine();
//     if (!numberInput.isEmpty()) {
//         try {
//             playerToEdit.number = Integer.parseInt(numberInput);
//         } catch (NumberFormatException e) {
//             System.out.println("Invalid input for jersey number. Keeping current value.");
//         }
//     }

//     System.out.print("Enter new Weekly Salary (" + playerToEdit.weeklySalary + "): ");
//     String salaryInput = scn.nextLine();
//     if (!salaryInput.isEmpty()) {
//         try {
//             playerToEdit.weeklySalary = Integer.parseInt(salaryInput);
//         } catch (NumberFormatException e) {
//             System.out.println("Invalid input for salary. Keeping current value.");
//         }
//     }

//     System.out.println("Player info updated successfully.");
//     savePlayers(); // Save updated players to the file
// }



// public HashMap<String, Double> calculateAverageSalaryByClub(List<Player> players) {
//     HashMap<String, Integer> totalSalaries = new HashMap<>();
//     HashMap<String, Integer> playerCounts = new HashMap<>();

//     // Step 1: Aggregate total salaries and player counts for each club
//     for (Player player : players) {
//         String club = player.getClub();
//         int salary = player.getWeeklySalary();

//         totalSalaries.put(club, totalSalaries.getOrDefault(club, 0) + salary);
//         playerCounts.put(club, playerCounts.getOrDefault(club, 0) + 1);
//     }

//     // Step 2: Calculate average salary for each club
//     HashMap<String, Double> averageSalaries = new HashMap<>();
//     for (String club : totalSalaries.keySet()) {
//         int totalSalary = totalSalaries.get(club);
//         int count = playerCounts.get(club);
//         double average = (double) totalSalary / count; // Compute average
//         averageSalaries.put(club, average);
//     }

//     return averageSalaries;
// }





}
