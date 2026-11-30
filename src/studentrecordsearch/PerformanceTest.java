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

        // Different input sizes for the experiment

        int[] inputSizes = {1000, 2000, 5000, 10000, 20000};

        // Number of repetitions for each experiment

        int repetitions = 5;

        System.out.println("===== Performance Test =====");

        // Table Header

        System.out.println(

                "\nInput Size | Linear Insert (ns) | Binary Insert (ns)"

                        + " | Linear Search (ns) | Binary Search (ns)"

        );

        System.out.println(

                "--------------------------------------------------------------------------------"

        );

        // Test every input size

        for (int capacity : inputSizes) {

            long totalLinearInsert = 0;

            long totalBinaryInsert = 0;

            long totalLinearSearch = 0;

            long totalBinarySearch = 0;

            // Repeat each experiment at least 5 times

            for (int r = 0; r < repetitions; r++) {

                // Create new systems for every repetition

                LinearSearchSystem linear =

                        new LinearSearchSystem(capacity);

                BinarySearchSystem binary =

                        new BinarySearchSystem(capacity);

                /*

                 * -------------------------

                 * LINEAR INSERTION

                 * -------------------------

                 */

                long startLinearInsert = System.nanoTime();

                for (int i = 0; i < capacity; i++) {

                    Student s =

                            new Student(i + 1, "Student" + (i + 1), "CS");

                    linear.insert(s);

                }

                long endLinearInsert = System.nanoTime();

                totalLinearInsert +=

                        (endLinearInsert - startLinearInsert);

                /*

                 * -------------------------

                 * BINARY INSERTION

                 * -------------------------

                 */

                long startBinaryInsert = System.nanoTime();

                for (int i = 0; i < capacity; i++) {

                    Student s =

                            new Student(i + 1, "Student" + (i + 1), "CS");

                    binary.insert(s);

                }

                long endBinaryInsert = System.nanoTime();

                totalBinaryInsert +=

                        (endBinaryInsert - startBinaryInsert);

                /*

                 * -------------------------

                 * SEARCH

                 * -------------------------

                 */

                // Search for an ID near the middle of the data

                int searchID = capacity / 2;

                // Linear Search

                long startLinearSearch = System.nanoTime();

                linear.search(searchID);

                long endLinearSearch = System.nanoTime();

                totalLinearSearch +=

                        (endLinearSearch - startLinearSearch);

                // Binary Search

                long startBinarySearch = System.nanoTime();

                binary.search(searchID);

                long endBinarySearch = System.nanoTime();

                totalBinarySearch +=

                        (endBinarySearch - startBinarySearch);

            }

            /*

             * Calculate average execution time

             */

            long averageLinearInsert =

                    totalLinearInsert / repetitions;

            long averageBinaryInsert =

                    totalBinaryInsert / repetitions;

            long averageLinearSearch =

                    totalLinearSearch / repetitions;

            long averageBinarySearch =

                    totalBinarySearch / repetitions;

            /*

             * Display results

             */

            System.out.println(

                    capacity + " | "

                    + averageLinearInsert + " | "

                    + averageBinaryInsert + " | "

                    + averageLinearSearch + " | "

                    + averageBinarySearch

            );

        }

    }

}
 