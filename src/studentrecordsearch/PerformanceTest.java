/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentrecordsearch;

/**
 *
 * @author sadeem
 */
public class PerformanceTest {
    public static void main(String[] args) {

        // Define the array capacity
        int capacity = 10000;

        // Create objects of both search systems
        LinearSearchSystem linear = new LinearSearchSystem(capacity);
        BinarySearchSystem binary = new BinarySearchSystem(capacity);


        // Measure Linear Search System insertion time
        long startLinearInsert = System.nanoTime();

        // Insert students into Linear Search System
        for (int i = 0; i < capacity; i++) {
            Student s = new Student(i + 1, "Student" + (i + 1), "CS");
            linear.insert(s);
        }

        long endLinearInsert = System.nanoTime();

        // Calculate Linear Search insertion time
        long linearInsertTime = endLinearInsert - startLinearInsert;


        // Measure Binary Search System insertion time
        long startBinaryInsert = System.nanoTime();

        // Insert students into Binary Search System
        for (int i = 0; i < capacity; i++) {
            Student s = new Student(i + 1, "Student" + (i + 1), "CS");
            binary.insert(s);
        }

        long endBinaryInsert = System.nanoTime();

        // Calculate Binary Search insertion time
        long binaryInsertTime = endBinaryInsert - startBinaryInsert;


        // Define the student ID to search for
        int searchID = 7500;


        // Measure Linear Search System search time
        long startLinearSearch = System.nanoTime();

        // Search for the student using Linear Search
        linear.search(searchID);

        long endLinearSearch = System.nanoTime();

        // Calculate Linear Search time
        long linearSearchTime = endLinearSearch - startLinearSearch;


        // Measure Binary Search System search time
        long startBinarySearch = System.nanoTime();

        // Search for the student using Binary Search
        binary.search(searchID);

        long endBinarySearch = System.nanoTime();

        // Calculate Binary Search time
        long binarySearchTime = endBinarySearch - startBinarySearch;


        // Display the performance test results
        System.out.println("===== Performance Test =====");

        // Display insertion times
        System.out.println("\nInsertion Time:");
        System.out.println("Linear Search System: " + linearInsertTime + " ns");
        System.out.println("Binary Search System: " + binaryInsertTime + " ns");

        // Display search times
        System.out.println("\nSearch Time:");
        System.out.println("Linear Search System: " + linearSearchTime + " ns");
        System.out.println("Binary Search System: " + binarySearchTime + " ns");

    }

}
