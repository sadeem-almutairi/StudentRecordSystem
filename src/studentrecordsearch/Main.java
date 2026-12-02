/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentrecordsearch;

import java.util.Scanner;

/**
 *
 * @author sadeem
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        BinarySearchSystem binary = new BinarySearchSystem(1000);
        LinearSearchSystem linear = new LinearSearchSystem(1000);

        int choice;

        do { // still need preformance test

            // Display the menu
            System.out.println("\n===== Student Record Search =====");
            System.out.println("1. Add Student");
            System.out.println("2. Search using Linear Search");
            System.out.println("3. Search using Binary Search");
            System.out.println("4. Display Unsorted Records");
            System.out.println("5. Display Sorted Records");
            System.out.println("6. Run Performance Test");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1: { // adding the student in both systems (linear and binary)

                    System.out.print("Enter student ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    // Check for duplicate IDs
                    if (binary.search(id) != null) {
                        System.out.println("Student ID already exists!");
                        break;
                    }

                    System.out.print("Enter student name: ");
                    String name = input.nextLine();

                    System.out.print("Enter student major: ");
                    String major = input.nextLine();

                    // Create a student object
                    Student student = new Student(id, name, major);

                    // Insert the student into both systems
                    if (binary.insert(student) && linear.insert(student)) {
                        System.out.println("Student added successfully!");

                    } else {
                        System.out.println("Insertion failed: Array is full!");
                    }

                    break;
                }

                case 2: {

                    System.out.print("Enter student ID: ");
                    int id = input.nextInt();

                    // Search using Linear Search
                    Student result = linear.search(id);

                    if (result != null) {
                        System.out.println("Student found!");
                        System.out.println(result);
                    } else {
                        System.out.println("Student not found!");
                    }

                    break;
                }

                case 3: {

                    System.out.print("Enter student ID: ");
                    int id = input.nextInt();

                    // Search using Binary Search
                    Student result = binary.search(id);

                    if (result != null) {
                        System.out.println("Student found!");
                        System.out.println(result);
                    } else {
                        System.out.println("Student not found!");
                    }

                    break;
                }

                case 4:

                    System.out.println("\nUnsorted Student Records:");
                    linear.display();

                    break;

                case 5:

                    System.out.println("\nSorted Student Records:");
                    binary.display();

                    break;
                    
                case 6:
                    
                    PerformanceTest.runTests();
                    break;

                case 0:

                    System.out.println("Goodbye!");

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

    }
    
}
