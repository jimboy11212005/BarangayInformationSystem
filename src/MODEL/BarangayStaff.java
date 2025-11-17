/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MODEL;

/**
 *
 * @author NEC
 */
public class BarangayStaff {
    private String staffId;
    private String name;
    private String role;

    public BarangayStaff(String staffId, String name, String role) {
        this.staffId = staffId;
        this.name = name;
        this.role = role;
    }

    public String getStaffId() { return staffId; }
    public String getName() { return name; }
    public String getRole() { return role; }

    public void displayStaffInfo() {
        System.out.println("Staff ID: " + staffId + ", Name: " + name + ", Role: " + role);
    }
}
