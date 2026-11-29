/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentrecordsearch;

/**
 *
 * @author sadeem
 */
public class BinarySearchSystem {
    private Student[] arr;
    private int size = 0;

    // Constructor
    public BinarySearchSystem(int capacity) {
        arr = new Student[capacity];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // Insert a student into the sorted array
    public boolean insert(Student student) {

        // Check if the array is full
        if (size == arr.length) {
            return false;
        }

        int i = size - 1; // to start from last occupied index

        // Shift larger IDs one position to the right
        while (i >= 0 && arr[i].getId() > student.getId()) {// as long as the index is 0-->size-1 and the id of the new student is less than the id of existing students
            arr[i + 1] = arr[i];
            i--;
        }

        // Insert the student in the correct position
        arr[i + 1] = student;
        size++;
        return true;
    }

    // Search for a student using Binary Search
    public Student search(int id) {

        int low = 0;
        int high = size - 1;

        while (low <= high) {

            int mid = (high + low) / 2;

            if (arr[mid].getId() == id) {

                return arr[mid];

            } else if (arr[mid].getId() < id) {

                low = mid + 1;

            } else {

                high = mid - 1;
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
