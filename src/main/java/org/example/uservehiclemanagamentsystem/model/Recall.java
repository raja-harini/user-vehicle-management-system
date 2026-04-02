package org.example.uservehiclemanagamentsystem.model;

public class Recall {
    private String recallId;
    private String vehicleId;
    private String issue;
    private int year;

    public Recall() {
    }

    public Recall(String recallId, String vehicleId, String issue, int year) {
        this.recallId = recallId;
        this.vehicleId = vehicleId;
        this.issue = issue;
        this.year = year;
    }

    public String getRecallId() {
        return recallId;
    }

    public void setRecallId(String recallId) {
        this.recallId = recallId;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getIssue() {
        return issue;
    }

    public void setIssue(String issue) {
        this.issue = issue;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}