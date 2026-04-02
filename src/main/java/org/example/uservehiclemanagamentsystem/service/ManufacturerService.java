package org.example.uservehiclemanagamentsystem.service;

import org.example.uservehiclemanagamentsystem.model.Manufacturer;
import org.example.uservehiclemanagamentsystem.repository.ManufacturerRepository;

public class ManufacturerService {
    private ManufacturerRepository manufacturerRepository =new ManufacturerRepository();

    public void addManufacturers(String manufacturerId, String name, String loc, int inc, int yrlymanufacture){
        if(manufacturerRepository.existsManufacturer(manufacturerId)){
            System.out.println("Manufacturer exists");
            return;
        }
        manufacturerRepository.addManufacturer(new Manufacturer(manufacturerId,name,loc, inc, yrlymanufacture));
        System.out.println("Manufacturers added successfully");
    }
    public void viewManufacturers(String id){
        Manufacturer manufacturer = manufacturerRepository.getManufacturer(id);
        if(manufacturer ==null){
            System.out.println("Not found");
        }
        else{
            System.out.println(manufacturer.getManufacturerID()+" "+ manufacturer.getManufacturerName()+" "+ manufacturer.getLocation()+" "+ manufacturer.getAnnualIncome()+" "+ manufacturer.getYearlyManufactures());
        }
        System.out.println("Manufacturer is shown successfully");
    }
    public void viewAllManufacturers(){
        for (Manufacturer manufacturer : manufacturerRepository.getAllManufacturer().values()){
            System.out.println(manufacturer.getManufacturerID()+" "+ manufacturer.getManufacturerName()+" "+ manufacturer.getLocation()+" "+ manufacturer.getAnnualIncome()+" "+ manufacturer.getYearlyManufactures());
        }
        System.out.println("Manufacturers shown successfully");
    }
    public void updateManufacturers(String manufacturerId, String name, String loc, int inc, int yrlymanufacture){
        if(!manufacturerRepository.existsManufacturer(manufacturerId)){
            System.out.println("Not found");
            return;
        }
        manufacturerRepository.updateManufacturer(manufacturerId,name,loc, inc, yrlymanufacture);
        System.out.println("Manufacturers updated successfully");
    }
    public void deleteManufacturers(String id){
        manufacturerRepository.deleteManufacturer(id);
        System.out.println("Manufacturers deleted successfully");
    }
}
