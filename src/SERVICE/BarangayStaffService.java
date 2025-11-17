/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package SERVICE;

import MODEL.BarangayStaff;
import java.util.*;

/**
 *
 * @author NEC
 */
public class BarangayStaffService {
    private final List<BarangayStaff> staffList = new ArrayList<>();

    public void addStaff(BarangayStaff s) {
        staffList.add(s);
    }

    public void removeStaff(String staffId) {
        staffList.removeIf(s -> s.getStaffId().equals(staffId));
    }

    public BarangayStaff findStaffById(String staffId) {
        for (BarangayStaff s : staffList) {
            if (s.getStaffId().equals(staffId)) return s;
        }
        return null;
    }

    public List<BarangayStaff> getAllStaff() {
        return staffList;
    }
}
