package org.example.uservehiclemanagamentsystem.service;

import org.example.uservehiclemanagamentsystem.model.User;
import org.example.uservehiclemanagamentsystem.repository.UserRepository;

import java.util.ArrayList;
import java.util.List;

public class UserService {
    private UserRepository userRepository=new UserRepository();

    public void addUsers(String userId, String name, List<String> vehicleId){
        if(userRepository.existsUser(userId)){
            System.out.println("User exists");
            return;
        }
        userRepository.addUser(new User(userId,name,vehicleId));
        System.out.println("Users added successfully");
    }
    public void viewUsers(String id){
        User user =userRepository.getUser(id);
        if(user ==null){
            System.out.println("Not found");
        }
        else{
            System.out.println(user.getUserID()+" "+ user.getUserName()+" "+ user.getVehicleID());
        }
        System.out.println("User is shown successfully");
    }
    public void viewAllUsers(){
        for (User user :userRepository.getAllUsers().values()){
            System.out.println(user.getUserID()+" "+ user.getUserName()+" "+ user.getVehicleID());
        }
        System.out.println("Users shown successfully");
    }
    public void updateUsers(String id, String name, List<String> vehicleIds){
        if(!userRepository.existsUser(id)){
            System.out.println("Not found");
            return;
        }
        userRepository.updateUser(id, name, vehicleIds);
        System.out.println("Users updated successfully");
    }
    public void deleteUsers(String id){
        if(!userRepository.existsUser(id)){
            System.out.println("Not found");
            return;
        }
        userRepository.deleteUser(id);
        System.out.println("Users deleted successfully");
    }
    public void assignVehicle(String userId, String vehicleId) {
        User user = userRepository.getUser(userId);
        if(user.getVehicleID() == null){
            user.setVehicleID(new ArrayList<>());
        }
        user.getVehicleID().add(vehicleId);
    }
}