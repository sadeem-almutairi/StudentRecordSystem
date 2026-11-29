/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentrecordsearch;

/**
 *
 * @author sadeem
 */
public class LinearSearchSystem {
    private Student[] arr;
    private int size = 0;
    
    // Constructor
    public LinearSearchSystem(int capacity) {
        arr = new Student[capacity];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // Insert a student into the array
    public boolean insert(Student student) {

        // Check if the array is full
        if (size == arr.length) {
            return false;
        }

        // Insert the student at the end of the array
        arr[size] = student;
        size++;

        return true;
    }

    // Search for a student using Linear Search
    public Student search(int id) {

        // Search through the array one by one
        for (int i = 0; i < size; i++) {

            if (arr[i].getId() == id) {
                return arr[i];
            }
        }

        // Student was not found
        return null;
    }

    // Display all students
    public void display() {

        for (int i = 0; i < size; i++) {
            System.out.println(arr[i]);
        }
    }

}

