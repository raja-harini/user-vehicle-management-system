package org.example.uservehiclemanagamentsystem.model;

public class Vehicle {
    private String vehicleID;
    private String modelNumber;
    private String modelName;
    private String manufacturerID;
    private int yearOfManufacture;

    public Vehicle() {
    }

    public Vehicle(String vehicleID, String modelNumber, String modelName, String manufacturerID, int yearOfManufacture) {
        this.vehicleID = vehicleID;
        this.modelNumber = modelNumber;
        this.modelName = modelName;
        this.manufacturerID = manufacturerID;
        this.yearOfManufacture = yearOfManufacture;
    }

    public String getVehicleID() {
        return vehicleID;
    }

    public void setVehicleID(String vehicleID) {
        this.vehicleID = vehicleID;
    }

    public String getModelNumber() {
        return modelNumber;
    }

    public void setModelNumber(String modelNumber) {
        this.modelNumber = modelNumber;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public String getManufacturerID() {
        return manufacturerID;
    }

    public void setManufacturerID(String manufacturerID) {
        this.manufacturerID = manufacturerID;
    }

    public int getYearOfManufacture() {
        return yearOfManufacture;
    }

    public void setYearOfManufacture(int yearOfManufacture) {
        this.yearOfManufacture = yearOfManufacture;
    }
}
