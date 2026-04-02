package org.example.uservehiclemanagamentsystem.model;

import java.util.List;

public class User {
    private String userID;
    private String userName;
    private List<String> vehicleID;

    public User() {
    }

    public User(String userID, String userName, List<String> vehicleID) {
        this.userID = userID;
        this.userName = userName;
        this.vehicleID = vehicleID;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public List<String> getVehicleID() {
        return vehicleID;
    }

    public void setVehicleID(List<String> vehicleID) {
        this.vehicleID = vehicleID;
    }
}
