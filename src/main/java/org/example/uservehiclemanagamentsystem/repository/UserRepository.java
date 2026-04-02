package org.example.uservehiclemanagamentsystem.repository;

import org.example.uservehiclemanagamentsystem.model.User;

import java.util.HashMap;
import java.util.List;

public class UserRepository {
    private static HashMap<String, User> userDB=new HashMap<>();

    public void addUser(User user){
        userDB.put(user.getUserID(),user);
    }
    public User getUser(String id){
        return userDB.get(id);
    }
    public HashMap<String,User> getAllUsers(){
        return userDB;
    }
    public void updateUser(String userId, String name, List<String> vehicleIds) {
        if(userDB.containsKey(userId)){
            User user = userDB.get(userId);
            user.setUserName(name);
            user.setVehicleID(vehicleIds);
        }
    }
    public void deleteUser(String id){
        userDB.remove(id);
    }
    public boolean existsUser(String id){
        return userDB.containsKey(id);
    }
}
