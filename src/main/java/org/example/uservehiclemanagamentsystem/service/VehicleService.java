package org.example.uservehiclemanagamentsystem.service;

import org.example.uservehiclemanagamentsystem.model.Vehicle;
import org.example.uservehiclemanagamentsystem.repository.VehicleRepository;

public class VehicleService {
    private VehicleRepository vehicleRepository =new VehicleRepository();

    public void addVehicles(String vehicleId, String modelno, String modelname, String manufacturerId, int year){
        if(vehicleRepository.existsVehicle(vehicleId)){
            System.out.println("Vehicle exists");
            return;
        }
        vehicleRepository.addVehicle(new Vehicle(vehicleId,modelno,modelname,manufacturerId,year));
        System.out.println("Vehicles added successfully");
    }
    public void viewVehicles(String id){
        Vehicle vehicle = vehicleRepository.getVehicle(id);
        if(vehicle ==null){
            System.out.println("Not found");
        }
        else{
            System.out.println(vehicle.getVehicleID()+" "+ vehicle.getModelNumber()+" "+ vehicle.getModelName()+" "+vehicle.getManufacturerID()+" "+vehicle.getYearOfManufacture());
        }
        System.out.println("Vehicle is shown successfully");
    }
    public void viewAllVehicles(){
        for (Vehicle vehicle : vehicleRepository.getAllVehicles().values()){
            System.out.println(vehicle.getVehicleID()+" "+ vehicle.getModelNumber()+" "+ vehicle.getModelName()+" "+vehicle.getManufacturerID()+" "+vehicle.getYearOfManufacture());
        }
        System.out.println("Vehicles shown successfully");
    }
    public void updateVehicles(String vehicleId, String modelno, String modelname, String manufaturerId, int year){
        if(!vehicleRepository.existsVehicle(vehicleId)){
            System.out.println("Not found");
            return;
        }
        vehicleRepository.updateVehicle(vehicleId,modelno,modelname,manufaturerId,year);
        System.out.println("Vehicles updated successfully");
    }
    public void deleteVehicles(String id){
        vehicleRepository.deleteVehicle(id);
        System.out.println("Vehicles deleted successfully");
    }
}
