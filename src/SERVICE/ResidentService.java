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
public class ResidentService {
    private List<Resident> residents = new ArrayList<>();

    public void addResident(Resident r) {
        residents.add(r);
    }

    public void updateResident(int id, Resident updated) {
        for (Resident r : residents) {
            if (r.getResidentId() == id) {
                r.setName(updated.getName());
                r.setAge(updated.getAge());
                r.setGender(updated.getGender());
                r.setAddress(updated.getAddress());
                r.setHouseholdNo(updated.getHouseholdNo());
                r.setContactNo(updated.getContactNo());
                r.setVoter(updated.isVoter());
            }
        }
    }

    public void deleteResident(int id) {
        residents.removeIf(r -> r.getResidentId() == id);
    }

    public Resident findResidentById(int id) {
        for (Resident r : residents) {
            if (r.getResidentId() == id) return r;
        }
        return null;
    }

    public List<Resident> searchResidentByName(String keyword) {
        List<Resident> result = new ArrayList<>();
        for (Resident r : residents) {
            if (r.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(r);
            }
        }
        return result;
    }

    public List<Resident> getAllResidents() {
        return residents;
    }
}
