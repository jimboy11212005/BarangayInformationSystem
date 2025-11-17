/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import java.util.*;
import MODEL.*;
import SERVICE.*;
import Util.*;

public class MainApp {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            ResidentService residentService = new ResidentService();
            ReportService reportService = new ReportService();
            FileManager fileManager = new FileManager();
            
            // Try loading existing data
            List<Resident> loadedResidents = fileManager.loadResidents("residents.dat");
            for (Resident r : loadedResidents) {
                residentService.addResident(r);
            }
            
            int choice;
            do {
                System.out.println("\n===============================");
                System.out.println("   BARANGAY INFORMATION SYSTEM");
                System.out.println("===============================");
                System.out.println("1. Add Resident");
                System.out.println("2. View All Residents");
                System.out.println("3. Search Resident by Name");
                System.out.println("4. Delete Resident");
                System.out.println("5. Generate Barangay Report");
                System.out.println("6. Save Residents to File");
                System.out.println("0. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                sc.nextLine(); // consume newline
                
                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter Resident ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Gender (Male/Female): ");
                        String gender = sc.nextLine();
                        System.out.print("Enter Address: ");
                        String address = sc.nextLine();
                        System.out.print("Enter Household No: ");
                        String householdNo = sc.nextLine();
                        System.out.print("Enter Contact No: ");
                        String contactNo = sc.nextLine();
                        System.out.print("Is Voter? (true/false): ");
                        boolean voter = sc.nextBoolean();
                        
                        Resident newResident = new Resident(id, name, age, gender, address, householdNo, contactNo, voter);
                        residentService.addResident(newResident);
                        System.out.println("[✔] Resident added successfully!");
                    }
                    
                    case 2 -> {
                        System.out.println("\n--- RESIDENT LIST ---");
                        for (Resident r : residentService.getAllResidents()) {
                            r.displayResidentInfo();
                        }
                    }
                    
                    case 3 -> {
                        System.out.print("Enter name to search: ");
                        String keyword = sc.nextLine();
                        List<Resident> results = residentService.searchResidentByName(keyword);
                        if (results.isEmpty()) {
                            System.out.println("[!] No matching residents found.");
                        } else {
                            for (Resident r : results) {
                                r.displayResidentInfo();
                            }
                        }
                    }
                    
                    case 4 -> {
                        System.out.print("Enter Resident ID to delete: ");
                        int deleteId = sc.nextInt();
                        sc.nextLine();
                        residentService.deleteResident(deleteId);
                        System.out.println("[✔] Resident deleted successfully!");
                    }
                    
                    case 5 -> reportService.generateReport(residentService.getAllResidents());
                    
                    case 6 -> fileManager.saveResidents(residentService.getAllResidents(), "residents.dat");
                    
                    case 0 -> {
                        System.out.println("Exiting... Saving data...");
                        fileManager.saveResidents(residentService.getAllResidents(), "residents.dat");
                        System.out.println("Goodbye!");
                    }
                    
                    default -> System.out.println("[!] Invalid choice. Please try again.");
                }
                
            } while (choice != 0);
        }
    }
}
