package org.example.uservehiclemanagamentsystem.service;

import org.example.uservehiclemanagamentsystem.model.*;
import org.example.uservehiclemanagamentsystem.repository.*;

public class RecallService {

    private RecallRepository recallRepository = new RecallRepository();
    private VehicleRepository vehicleRepository = new VehicleRepository();
    private ManufacturerRepository manufacturerRepository = new ManufacturerRepository();

    public void addRecall(String id, String vehicleId, String issue, int year) {

        if (recallRepository.existsRecall(id)) {
            System.out.println("Recall already exists");
            return;
        }

        if (!vehicleRepository.existsVehicle(vehicleId)) {
            System.out.println("Vehicle not found");
            return;
        }

        recallRepository.addRecall(new Recall(id, vehicleId, issue, year));
        System.out.println("Recall added");
    }

    public void searchByModel(String modelName) {
        for (Recall r : recallRepository.getAllRecalls()) {

            Vehicle v = vehicleRepository.getVehicle(r.getVehicleId());

            if (v != null && v.getModelName().equalsIgnoreCase(modelName)) {
                print(r, v);
            }
        }
    }

    public void searchByYear(int year) {
        for (Recall r : recallRepository.getAllRecalls()) {
            if (r.getYear() == year) {
                Vehicle v = vehicleRepository.getVehicle(r.getVehicleId());
                print(r, v);
            }
        }
    }

    public void searchByManufacturer(String manufacturerName) {
        for (Recall r : recallRepository.getAllRecalls()) {

            Vehicle v = vehicleRepository.getVehicle(r.getVehicleId());

            if (v != null) {
                Manufacturer m = manufacturerRepository.getManufacturer(v.getManufacturerID());

                if (m != null && m.getManufacturerName().equalsIgnoreCase(manufacturerName)) {
                    print(r, v);
                }
            }
        }
    }

    private void print(Recall r, Vehicle v) {
        System.out.println("RecallID: " + r.getRecallId()
                + " Vehicle: " + v.getModelName()
                + " Issue: " + r.getIssue()
                + " Year: " + r.getYear());
    }
}