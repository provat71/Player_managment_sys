package com.example.demo1.requests;


import jdk.dynalink.beans.StaticClass;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class NetworkUtil {

     static Socket socket;
     static ObjectOutputStream oos;
     static ObjectInputStream ois;
     static String clubName;

    public NetworkUtil () {
        try {
            socket = new Socket("localhost", 44444);
            oos =  new ObjectOutputStream(socket.getOutputStream());
            ois = new ObjectInputStream(socket.getInputStream());
        } catch (Exception e ) {
            System.out.println("server connect failed");
        }
    }

    public static Socket getSocket () {
        return socket;
    }

    public static ObjectInputStream getOis () {
        return ois;
    }

    public static ObjectOutputStream getOos() {
        return oos;
    }

    public static void setClubName(String club) {
        clubName = club;
    }

    public static String getClubName() {
        return clubName;
    }
}