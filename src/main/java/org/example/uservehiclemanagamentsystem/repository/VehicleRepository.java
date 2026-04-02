package org.example.uservehiclemanagamentsystem.repository;

import org.example.uservehiclemanagamentsystem.model.Vehicle;

import java.util.HashMap;

public class VehicleRepository {
    private static HashMap<String, Vehicle> vehicleDB=new HashMap<>();

    public void addVehicle(Vehicle vehicle){
        vehicleDB.put(vehicle.getVehicleID(),vehicle);
    }
    public Vehicle getVehicle(String id){
        return vehicleDB.get(id);
    }
    public HashMap<String,Vehicle> getAllVehicles(){
        return vehicleDB;
    }
    public void updateVehicle(String vehicleId, String modelno, String modelname, String manufaturerId, int year){
        if(vehicleDB.containsKey(vehicleId)){
            Vehicle vehicle =vehicleDB.get(vehicleId);
            vehicle.setModelNumber(modelno);
            vehicle.setModelName(modelname);
            vehicle.setManufacturerID(manufaturerId);
            vehicle.setYearOfManufacture(year);
        }
    }
    public void deleteVehicle(String id){
        vehicleDB.remove(id);
    }
    public boolean existsVehicle(String id){
        return vehicleDB.containsKey(id);
    }
}
