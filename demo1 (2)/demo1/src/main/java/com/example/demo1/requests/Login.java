
package com.example.demo1.requests;


import java.io.Serializable;

public  class Login implements Serializable {
    String clubName;
    String password;
    boolean valid;

    public Login(String club, String pass, boolean val) {
        clubName = club;
        password = pass;
        this.valid  = val;
    }


    public String getClubName () {
        return clubName;
    }

    public String getPassword () {
        return password;
    }

    public boolean isValid() {
        return valid;
    }
}