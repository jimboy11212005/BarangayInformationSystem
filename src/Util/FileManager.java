/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Util;

import MODEL.Resident;
import java.io.*;
import java.util.*;


/**
 *
 * @author NEC
 */
public class FileManager {
    public void saveResidents(List<Resident> residents, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(residents);
            System.out.println("[✔] Residents saved successfully!");
        } catch (Exception e) {
            System.out.println("[✘] Error saving residents: " + e.getMessage());
        }
    }

    public List<Resident> loadResidents(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<Resident>) ois.readObject();
        } catch (Exception e) {
            System.out.println("[✘] Error loading residents: " + e.getMessage());
        }
        return new ArrayList<>();
    }

}
