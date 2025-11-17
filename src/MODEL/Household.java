/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MODEL;

import java.util.*;

/**
 *
 * @author NEC
 */
public class Household {
    private String householdNo;
    private List<Resident> members = new ArrayList<>();

    public Household(String householdNo) {
        this.householdNo = householdNo;
    }

    public String getHouseholdNo() { return householdNo; }

    public void addResident(Resident r) {
        members.add(r);
    }

    public void removeResident(int residentId) {
        members.removeIf(r -> r.getResidentId() == residentId);
    }

    public List<Resident> getAllMembers() {
        return members;
    }
}
