package com.example.demo1.ipldatabase;

public class Player {
    String name;
    String country;
    int age;
    double height;
    String club;
    String position;
    int number;
    int weeklySalary;

    public Player(String name, String country, int age, double height, String club, String position, int number, int weeklySalary) {
        this.name = name;
        this.country = country;
        this.age = age;
        this.height = height;
        this.club = club;
        this.position = position;
        this.number = number;
        this.weeklySalary = weeklySalary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public String getClub() {
        return club;
    }

    public void setClub(String club) {
        this.club = club;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public int getWeeklySalary() {
        return weeklySalary;
    }

    public void setWeeklySalary(int weeklySalary) {
        this.weeklySalary = weeklySalary;
    }

    public void display(){
        System.out.println("Name:"+name);
        System.out.println("Country:"+country);
        System.out.println("Age:"+age);
        System.out.println("Height:"+height);
        System.out.println("Club:"+club);
        if(number == -1){
            System.out.println("Gersy number:no number");
        }
        else
        {
            System.out.println(":"+name);

        }
        System.out.println("weekly salary:"+weeklySalary);
    }

    @Override
    public String toString() {
        return String.format(
                "Name: %s,\n Country: %s,\n Age: %d,\n Height: %.2f,\n Club: %s,\n Position: %s,\n Number: %d,\n Weekly Salary: %d",
                name, country, age, height, club, position, number, weeklySalary);
    }

}
