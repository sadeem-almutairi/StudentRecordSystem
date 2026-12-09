/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentrecordsearch;

import java.util.Random;

/**
 *
 * @author sadeem & nouf 
 */
public class PerformanceTest {

    // Number of repetitions (trials) for each experiment
    private static final int REPETITIONS = 5;

    // Number of searches done in one trial (we report the average time of one search)
    private static final int SEARCHES = 1000;

    public static void runTests() {

        // Different input sizes for the experiment
        int[] inputSizes = {1000, 2000, 5000, 10000, 20000};

        System.out.println("===== Performance Test =====");

        // Warm-up: run the experiments a few times without saving the results,
        // so Java finishes optimizing the code before we start measuring
        for (int w = 0; w < 20; w++) {
            int[] ascending = ascendingIds(2000);
            int[] random = shuffledIds(2000);
            timeLinearInsert(ascending);
            timeBinaryInsert(ascending);
            timeLinearInsert(random);
            timeBinaryInsert(random);
            timeLinearSearch(2000);
            timeBinarySearch(2000);
        }

        // Results: [input size][trial]
        double[][] linearInsertAsc = new double[inputSizes.length][REPETITIONS];
        double[][] binaryInsertAsc = new double[inputSizes.length][REPETITIONS];
        double[][] linearInsertRnd = new double[inputSizes.length][REPETITIONS];
        double[][] binaryInsertRnd = new double[inputSizes.length][REPETITIONS];
        double[][] linearSearch = new double[inputSizes.length][REPETITIONS];
        double[][] binarySearch = new double[inputSizes.length][REPETITIONS];

        // Test every input size
        for (int s = 0; s < inputSizes.length; s++) {

            int n = inputSizes[s];

            // The same IDs are used for both systems
            int[] ascending = ascendingIds(n); // 1, 2, 3, ..., n
            int[] random = shuffledIds(n);     // the same IDs in random order

            // Repeat each experiment 5 times
            for (int r = 0; r < REPETITIONS; r++) {

                linearInsertAsc[s][r] = timeLinearInsert(ascending);
                binaryInsertAsc[s][r] = timeBinaryInsert(ascending);

                linearInsertRnd[s][r] = timeLinearInsert(random);
                binaryInsertRnd[s][r] = timeBinaryInsert(random);

                linearSearch[s][r] = timeLinearSearch(n);
                binarySearch[s][r] = timeBinarySearch(n);
            }
        }

        // Display results
        printTable("Insertion of n records, ascending IDs (total time in ns)",
                inputSizes, linearInsertAsc, binaryInsertAsc);

        printTable("Insertion of n records, random order IDs (total time in ns)",
                inputSizes, linearInsertRnd, binaryInsertRnd);

        printTable("Search by ID (average time of one search in ns, " + SEARCHES + " searches per trial)",
                inputSizes, linearSearch, binarySearch);
    }

    /*
     * -------------------------
     * INPUT GENERATION
     * -------------------------
     */

    // IDs in ascending order: 1, 2, 3, ..., n
    private static int[] ascendingIds(int n) {
        int[] ids = new int[n];
        for (int i = 0; i < n; i++) {
            ids[i] = i + 1;
        }
        return ids;
    }

    // The same IDs (1 to n) in random order
    private static int[] shuffledIds(int n) {
        int[] ids = ascendingIds(n);
        Random random = new Random(270); // fixed seed: the same order in every run

        // Swap every element with a random element before it
        for (int i = n - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            int temp = ids[i];
            ids[i] = ids[j];
            ids[j] = temp;
        }
        return ids;
    }

    // Create the Student objects before timing, so the timer measures insertion only
    private static Student[] createStudents(int[] ids) {
        Student[] students = new Student[ids.length];
        for (int i = 0; i < ids.length; i++) {
            students[i] = new Student(ids[i], "Student" + ids[i], "CS");
        }
        return students;
    }

    /*
     * -------------------------
     * INSERTION
     * -------------------------
     */

    // Time of inserting all the students into a new LinearSearchSystem (ns)
    private static long timeLinearInsert(int[] ids) {
        Student[] students = createStudents(ids);
        LinearSearchSystem linear = new LinearSearchSystem(ids.length);

        long start = System.nanoTime();
        for (int i = 0; i < students.length; i++) {
            linear.insert(students[i]);
        }
        long end = System.nanoTime();

        return end - start;
    }

    // Time of inserting all the students into a new BinarySearchSystem (ns)
    private static long timeBinaryInsert(int[] ids) {
        Student[] students = createStudents(ids);
        BinarySearchSystem binary = new BinarySearchSystem(ids.length);

        long start = System.nanoTime();
        for (int i = 0; i < students.length; i++) {
            binary.insert(students[i]);
        }
        long end = System.nanoTime();

        return end - start;
    }

    /*
     * -------------------------
     * SEARCH
     * -------------------------
     */

    // The k-th ID to search for. The IDs are spread over the whole range 1..n,
    // so we do not search only for the first, the middle or the last record
    private static int searchId(int k, int n) {
        return 1 + (int) ((long) k * n / SEARCHES);
    }

    // Average time of one linear search in a system of n students (ns)
    private static double timeLinearSearch(int n) {
        LinearSearchSystem linear = new LinearSearchSystem(n);
        Student[] students = createStudents(ascendingIds(n));
        for (int i = 0; i < n; i++) {
            linear.insert(students[i]);
        }

        int found = 0;

        long start = System.nanoTime();
        for (int k = 0; k < SEARCHES; k++) {
            if (linear.search(searchId(k, n)) != null) {
                found++;
            }
        }
        long end = System.nanoTime();

        // Correctness check: every ID we searched for exists
        if (found != SEARCHES) {
            System.out.println("ERROR: linear search found " + found + " of " + SEARCHES);
        }

        return (double) (end - start) / SEARCHES;
    }

    // Average time of one binary search in a system of n students (ns)
    private static double timeBinarySearch(int n) {
        BinarySearchSystem binary = new BinarySearchSystem(n);
        Student[] students = createStudents(ascendingIds(n));
        for (int i = 0; i < n; i++) {
            binary.insert(students[i]);
        }

        int found = 0;

        long start = System.nanoTime();
        for (int k = 0; k < SEARCHES; k++) {
            if (binary.search(searchId(k, n)) != null) {
                found++;
            }
        }
        long end = System.nanoTime();

        // Correctness check: every ID we searched for exists
        if (found != SEARCHES) {
            System.out.println("ERROR: binary search found " + found + " of " + SEARCHES);
        }

        return (double) (end - start) / SEARCHES;
    }

    /*
     * -------------------------
     * OUTPUT
     * -------------------------
     */

    // Print one table: every trial and the mean, for both methods
    private static void printTable(String title, int[] inputSizes,
            double[][] linearTimes, double[][] binaryTimes) {

        System.out.println();
        System.out.println(title);

        System.out.printf("%-10s | %-8s | %14s | %14s | %14s | %14s | %14s | %14s%n",
                "Method", "n", "Trial 1", "Trial 2", "Trial 3", "Trial 4", "Trial 5", "Mean");

        System.out.println("-----------------------------------------------------------------------------------------------------------------------");

        for (int s = 0; s < inputSizes.length; s++) {
            printRow("A: Linear", inputSizes[s], linearTimes[s]);
            printRow("B: Binary", inputSizes[s], binaryTimes[s]);
        }
    }

    private static void printRow(String method, int n, double[] trials) {

        System.out.printf("%-10s | %-8d", method, n);

        double total = 0;

        for (int r = 0; r < trials.length; r++) {
            System.out.printf(" | %14.1f", trials[r]);
            total += trials[r];
        }

        // Calculate average execution time
        System.out.printf(" | %14.1f%n", total / trials.length);
    }

}
