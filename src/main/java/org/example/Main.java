package org.example;

import org.example.uservehiclemanagamentsystem.service.*;

import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ManufacturerService manufacturerService = new ManufacturerService();
    static VehicleService vehicleService = new VehicleService();
    static UserService userService = new UserService();
    static RecallService recallService = new RecallService();

    public static void main(String[] args) {

        while (true) {
            showMenu();
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // ---------------- MANUFACTURER ----------------
                case 1:
                    System.out.println("Enter Manufacturer ID:");
                    String mid = sc.nextLine();
                    System.out.println("Enter Name:");
                    String mname = sc.nextLine();
                    System.out.println("Enter Location:");
                    String loc = sc.nextLine();
                    System.out.println("Enter Income:");
                    int inc = sc.nextInt();
                    System.out.println("Enter Yearly Manufacture:");
                    int ym = sc.nextInt();
                    sc.nextLine();

                    manufacturerService.addManufacturers(mid, mname, loc, inc, ym);
                    break;

                case 2:
                    System.out.println("Enter Manufacturer ID:");
                    manufacturerService.viewManufacturers(sc.nextLine());
                    break;

                case 3:
                    manufacturerService.viewAllManufacturers();
                    break;

                case 4:
                    System.out.println("Enter Manufacturer ID:");
                    mid = sc.nextLine();
                    System.out.println("Enter Name:");
                    mname = sc.nextLine();
                    System.out.println("Enter Location:");
                    loc = sc.nextLine();
                    System.out.println("Enter Income:");
                    inc = sc.nextInt();
                    System.out.println("Enter Yearly Manufacture:");
                    ym = sc.nextInt();
                    sc.nextLine();

                    manufacturerService.updateManufacturers(mid, mname, loc, inc, ym);
                    break;

                case 5:
                    System.out.println("Enter Manufacturer ID:");
                    manufacturerService.deleteManufacturers(sc.nextLine());
                    break;

                // ---------------- VEHICLE ----------------
                case 6:
                    System.out.println("Enter Vehicle ID:");
                    String vid = sc.nextLine();
                    System.out.println("Enter Model No:");
                    String modelNo = sc.nextLine();
                    System.out.println("Enter Model Name:");
                    String modelName = sc.nextLine();
                    System.out.println("Enter Manufacturer ID:");
                    String manId = sc.nextLine();
                    System.out.println("Enter Year:");
                    int year = sc.nextInt();
                    sc.nextLine();

                    vehicleService.addVehicles(vid, modelNo, modelName, manId, year);
                    break;

                case 7:
                    System.out.println("Enter Vehicle ID:");
                    vehicleService.viewVehicles(sc.nextLine());
                    break;

                case 8:
                    vehicleService.viewAllVehicles();
                    break;

                case 9:
                    System.out.println("Enter Vehicle ID:");
                    vid = sc.nextLine();
                    System.out.println("Enter Model No:");
                    modelNo = sc.nextLine();
                    System.out.println("Enter Model Name:");
                    modelName = sc.nextLine();
                    System.out.println("Enter Manufacturer ID:");
                    manId = sc.nextLine();
                    System.out.println("Enter Year:");
                    year = sc.nextInt();
                    sc.nextLine();

                    vehicleService.updateVehicles(vid, modelNo, modelName, manId, year);
                    break;

                case 10:
                    System.out.println("Enter Vehicle ID:");
                    vehicleService.deleteVehicles(sc.nextLine());
                    break;

                // ---------------- USER ----------------
                case 11:
                    System.out.println("Enter User ID:");
                    String uid = sc.nextLine();
                    System.out.println("Enter Name:");
                    String uname = sc.nextLine();

                    userService.addUsers(uid, uname, new ArrayList<>());
                    break;

                case 12:
                    System.out.println("Enter User ID:");
                    userService.viewUsers(sc.nextLine());
                    break;

                case 13:
                    userService.viewAllUsers();
                    break;

                case 14:
                    System.out.println("Enter User ID:");
                    uid = sc.nextLine();
                    System.out.println("Enter Name:");
                    uname = sc.nextLine();

                    userService.updateUsers(uid, uname, new ArrayList<>());
                    break;

                case 15:
                    System.out.println("Enter User ID:");
                    userService.deleteUsers(sc.nextLine());
                    break;

                case 16:
                    System.out.println("Enter User ID:");
                    uid = sc.nextLine();
                    System.out.println("Enter Vehicle ID:");
                    vid = sc.nextLine();

                    userService.assignVehicle(uid, vid);
                    break;

                // ---------------- RECALL SEARCH ----------------

                case 17:
                    System.out.println("Enter Recall ID:");
                    String rid = sc.nextLine();
                    System.out.println("Enter Vehicle ID:");
                    String rvid = sc.nextLine();
                    System.out.println("Enter Issue:");
                    String issue = sc.nextLine();
                    System.out.println("Enter Year:");
                    int ryear = sc.nextInt();
                    sc.nextLine();

                    recallService.addRecall(rid, rvid, issue, ryear);
                    break;

                case 18:
                    System.out.println("Enter Model Name:");
                    recallService.searchByModel(sc.nextLine());
                    break;

                case 19:
                    System.out.println("Enter Year:");
                    recallService.searchByYear(sc.nextInt());
                    sc.nextLine();
                    break;

                case 20:
                    System.out.println("Enter Manufacturer Name:");
                    recallService.searchByManufacturer(sc.nextLine());
                    break;

                case 21:
                    System.out.println("Exit...");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    static void showMenu() {
        System.out.println("\n===== MENU =====");

        System.out.println("---- Manufacturer ----");
        System.out.println("1.Add 2.View 3.ViewAll 4.Update 5.Delete");

        System.out.println("---- Vehicle ----");
        System.out.println("6.Add 7.View 8.ViewAll 9.Update 10.Delete");

        System.out.println("---- User ----");
        System.out.println("11.Add 12.View 13.ViewAll 14.Update 15.Delete 16.AssignVehicle");

        System.out.println("---- Recall ----");
        System.out.println("17.Add Recall 18.Search by Model 19.Search by Year 20.Search by Manufacturer");

        System.out.println("21.Exit");
        System.out.print("Enter choice: ");
    }
}