/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MODEL;

/**
 *
 * @author NEC
 */
public class Resident {
    private int residentId;
    private String name;
    private int age;
    private String gender;
    private String address;
    private String householdNo;
    private String contactNo;
    private boolean voter;

    // Constructor
    public Resident(int residentId, String name, int age, String gender,
                    String address, String householdNo, String contactNo, boolean voter) {
        this.residentId = residentId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.address = address;
        this.householdNo = householdNo;
        this.contactNo = contactNo;
        this.voter = voter;
    }

    // Getters & Setters
    public int getResidentId() { return residentId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getHouseholdNo() { return householdNo; }
    public void setHouseholdNo(String householdNo) { this.householdNo = householdNo; }
    public String getContactNo() { return contactNo; }
    public void setContactNo(String contactNo) { this.contactNo = contactNo; }
    public boolean isVoter() { return voter; }
    public void setVoter(boolean voter) { this.voter = voter; }

    public void displayResidentInfo() {
        System.out.println("[" + residentId + "] " + name + ", Age: " + age +
                ", Gender: " + gender + ", Address: " + address +
                ", Household: " + householdNo + ", Contact: " + contactNo +
                ", Voter: " + (voter ? "Yes" : "No"));
    }
}