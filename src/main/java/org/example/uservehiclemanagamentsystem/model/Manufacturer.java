package org.example.uservehiclemanagamentsystem.model;

public class Manufacturer {
    private String manufacturerID;
    private String manufacturerName;
    private String location;
    private int annualIncome;
    private int yearlyManufactures;

    public Manufacturer() {
    }

    public Manufacturer(String manufacturerID, String manufacturerName, String location, int annualIncome, int yearlyManufactures) {
        this.manufacturerID = manufacturerID;
        this.manufacturerName = manufacturerName;
        this.location = location;
        this.annualIncome = annualIncome;
        this.yearlyManufactures = yearlyManufactures;
    }

    public String getManufacturerID() {
        return manufacturerID;
    }

    public void setManufacturerID(String manufacturerID) {
        this.manufacturerID = manufacturerID;
    }

    public String getManufacturerName() {
        return manufacturerName;
    }

    public void setManufacturerName(String manufacturerName) {
        this.manufacturerName = manufacturerName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getAnnualIncome() {
        return annualIncome;
    }

    public void setAnnualIncome(int annualIncome) {
        this.annualIncome = annualIncome;
    }

    public int getYearlyManufactures() {
        return yearlyManufactures;
    }

    public void setYearlyManufactures(int yearlyManufactures) {
        this.yearlyManufactures = yearlyManufactures;
    }
}
