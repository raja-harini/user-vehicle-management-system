package org.example.uservehiclemanagamentsystem.repository;

import org.example.uservehiclemanagamentsystem.model.Manufacturer;

import java.util.HashMap;

public class ManufacturerRepository {
    private static HashMap<String, Manufacturer> manufacturerDB=new HashMap<>();

    public void addManufacturer(Manufacturer manufacturer){
        manufacturerDB.put(manufacturer.getManufacturerID(), manufacturer);
    }
    public Manufacturer getManufacturer(String id){
        return manufacturerDB.get(id);
    }
    public HashMap<String,Manufacturer> getAllManufacturer(){
        return manufacturerDB;
    }
    public void updateManufacturer(String manufacturerId, String name, String loc, int inc, int yrlymanufacture){
        if(manufacturerDB.containsKey(manufacturerId)){
            Manufacturer manufacturer =manufacturerDB.get(manufacturerId);
            manufacturer.setManufacturerName(name);
            manufacturer.setLocation(loc);
            manufacturer.setAnnualIncome(inc);
            manufacturer.setYearlyManufactures(yrlymanufacture);
        }
    }
    public void deleteManufacturer(String id){
        manufacturerDB.remove(id);
    }
    public boolean existsManufacturer(String id){
        return manufacturerDB.containsKey(id);
    }
}
