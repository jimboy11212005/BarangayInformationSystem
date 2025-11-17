/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SERVICE;

import MODEL.Household;
import java.util.*;

/**
 *
 * @author NEC
 */
public class HouseholdService {
    private List<Household> households = new ArrayList<>();

    public void addHousehold(Household h) {
        households.add(h);
    }

    public Household findHousehold(String householdNo) {
        for (Household h : households) {
            if (h.getHouseholdNo().equals(householdNo)) return h;
        }
        return null;
    }

    public void removeHousehold(String householdNo) {
        households.removeIf(h -> h.getHouseholdNo().equals(householdNo));
    }

    public List<Household> getAllHouseholds() {
        return households;
    }
}
