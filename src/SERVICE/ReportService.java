/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SERVICE;

import MODEL.Resident;
import java.util.*;

/**
 *
 * @author NEC
 */
public class ReportService {
    public void generateReport(List<Resident> residents) {
        int total = residents.size();
        int voters = 0, males = 0, females = 0, minors = 0, adults = 0;

        for (Resident r : residents) {
            if (r.isVoter()) voters++;
            if (r.getGender().equalsIgnoreCase("male")) males++;
            if (r.getGender().equalsIgnoreCase("female")) females++;
            if (r.getAge() < 18) minors++;
            else adults++;
        }

        System.out.println("-----------------------------------------");
        System.out.println("            BARANGAY REPORT");
        System.out.println("-----------------------------------------");
        System.out.println("Total Residents: " + total);
        System.out.println("Total Voters: " + voters);
        System.out.println("Non-Voters: " + (total - voters));
        System.out.println("Male: " + males);
        System.out.println("Female: " + females);
        System.out.println("Minors (<18): " + minors);
        System.out.println("Adults (18+): " + adults);
        System.out.println("-----------------------------------------");
    }
}
