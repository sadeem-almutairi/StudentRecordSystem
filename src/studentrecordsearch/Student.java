/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentrecordsearch;

/**
 *
 * @author sadeem
 */
public class Student {
    private int id;
    private String name;
    private String major;

    // Constructor
    public Student(int id, String name, String major) {
        this.id = id;
        this.name = name;
        this.major = major;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getMajor() {
        return major;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    // Display student information
    @Override
    public String toString() {
        return "ID: " + id
                + ", Name: " + name
                + ", Major: " + major;
    }
    
}
