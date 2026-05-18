/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cs389simeonjauhiainenfinalproject;

import java.io.*;
import java.util.*;

/**
 *
 * @author simeo
 */
public class CS389SimeonJauhiainenFinalProject {

    /**
     * I: Refugee arrival statistics from CSV file 
     * P: Sort those statistics using various sorting algorithms and compare various sorting methods by running those methods 100 times to test for the median run time 
     * O: Intermediate steps of the sorting methods, array that's sorted before and after the sort, and the run times of the methods
     * @param args
     * @throws Exception
     */
    // Test the sorting methods performance
    public static void main(String[] args) throws Exception {
        // Import the file containing refugee arrivals
        File stats = new java.io.File("C:\\Users\\simeo\\OneDrive - Mount Mercy University\\Computer Science Courses\\CS 389\\Final Project\\Refugee Arrivals Fiscal Years 1980 to 2023.csv");
        Scanner scan = new Scanner(stats);

        // Checks whether the file exists
        if (!stats.exists()) {
            System.out.println("File doesn't exist");
            System.exit(0);
        }

        ArrayList<Data> data = new ArrayList(); // Stores array of row data objects
        ArrayList<String> columns = new ArrayList(); // Stores column headers
        int counter = 0; // Counter

        if (scan.hasNextLine()) { // Grabs the column name headers
            String nextword = scan.nextLine(); // Scan the row
            String words[] = nextword.split(","); // Split the columns in the row
            columns.add(words[0].replaceAll("[^a-zA-Z]", "")); // Grab year and remove weird characters from the word
            columns.add(words[1].replaceAll("[^a-zA-Z]", "")); // Grab number and remove weird characters from the word
        }

        while (scan.hasNextLine()) { // Loop over the entire file
            String nextword = scan.nextLine(); // Scan the row
            String words[] = nextword.split(","); // Split the columns in the row
            int yearInt = Integer.parseInt(words[0]); // Parse the string into an int from column 0
            int refugeesInt = Integer.parseInt(words[1]); // Parse the string into an int from column 1
            data.add(new Data(yearInt, refugeesInt)); // Create a data object with columns stored in it at add it to the array of objects
            counter++;
        }

        // Print the column headers
        System.out.printf("%s", columns.get(0));
        System.out.printf("%10s", columns.get(1));

        // Print all data objects
        for (int i = 0; i < data.size(); i++) {
            System.out.println();
            System.out.printf("%s", data.get(i).getYear());
            System.out.printf("%10s", data.get(i).getRefugees());
        }
        System.out.println();
        System.out.println();

        // Initialize lists to store run time values for testing purposes, counter variable, and time variable
        ArrayList<Integer> t1 = new ArrayList();
        ArrayList<Integer> t2 = new ArrayList();
        ArrayList<Integer> t3 = new ArrayList();
        counter = 0;
        int t = 0;

        // Copy array of data objects
        ArrayList<Data> arr1 = new ArrayList();
        ArrayList<Data> arr2 = new ArrayList();
        ArrayList<Data> arr3 = new ArrayList();
        arr1.addAll(data);
        arr2.addAll(data);
        arr3.addAll(data);

        PrintStream originalOut = System.out; // Store original system output setting
        // Will disable the system output
        PrintStream cancelOut = new PrintStream(new OutputStream() {
            @Override
            public void write(int b) {
                // no-op 
            }
        });
        System.setOut(cancelOut); // Disable system output

        do { // Run this block 100 times
            t = (int) System.currentTimeMillis(); // Start time
            Collections.sort(arr1, Comparator.comparingInt(Data::getRefugees)); // Test Collections.sort() method
            t = (int) System.currentTimeMillis() - t; // Get end time to calculate the run time
            t1.add(t); // Add the time to the list

            t = (int) System.currentTimeMillis(); // Start time
            MergeSort.mergeSort(arr2, 0, arr2.size() - 1); // Test single threaded merge sort
            t = (int) System.currentTimeMillis() - t; // Get end time to calculate run time
            t2.add(t); // Add the time to the list

            t = (int) System.currentTimeMillis(); // Start time
            MergeSort.threadedSort(arr3); // Test multi-threaded merge sort
            t = (int) System.currentTimeMillis() - t; // Get end time to calculate run time
            t3.add(t); // Add the time to the list
            counter++;

        } while (counter < 100); // Run this block once

        System.setOut(originalOut); // Enable system output

        t = (int) System.currentTimeMillis(); // Start time
        Collections.sort(arr1, Comparator.comparingInt(Data::getRefugees)); // Test Collections.sort() method
        t = (int) System.currentTimeMillis() - t; // Get end time to calculate the run time

        System.out.println("Time spent for Collections sort: " + t + "ms");
        System.out.println("Sorted dataset after Collections sort:");
        System.out.printf("%s", columns.get(0));
        System.out.printf("%10s", columns.get(1));
        System.out.println();
        for (int i = 0; i < arr1.size(); i++) { // Print the sorted elements
            System.out.printf("%d", arr1.get(i).getYear());
            System.out.printf("%10d", arr1.get(i).getRefugees());
            System.out.println();
        }
        System.out.println();

        // Test custom single-threaded merge sort (recursive merge) implementation
        t = (int) System.currentTimeMillis(); // Start time
        MergeSort.mergeSort(arr2, 0, arr2.size() - 1); // Test single threaded merge sort method
        t = (int) System.currentTimeMillis() - t; // Get end time to calculate the run time
        System.out.println();
        System.out.println("Time spent for single threaded merge sort: " + t + "ms");
        System.out.println("Sorted dataset after single threaded merge sort:");
        System.out.printf("%s", columns.get(0));
        System.out.printf("%10s", columns.get(1));
        System.out.println();
        for (int i = 0; i < arr2.size(); i++) { // Print the sorted elements
            System.out.printf("%d", arr2.get(i).getYear());
            System.out.printf("%10d", arr2.get(i).getRefugees());
            System.out.println();
        }
        System.out.println();

        // Test custom (multi-threaded) merge sort (recursive merge) implementation
        t = (int) System.currentTimeMillis(); // Start time
        MergeSort.threadedSort(arr3); // Test multi-thread merge sort method
        t = (int) System.currentTimeMillis() - t; // Get end time to calculate the run time
        System.out.println();
        System.out.println("Time spent for multi-threaded merge sort: " + t + "ms");
        System.out.println("Sorted dataset after multi-threaded merge sort:");
        System.out.printf("%s", columns.get(0));
        System.out.printf("%10s", columns.get(1));
        System.out.println();
        for (int i = 0; i < arr3.size(); i++) { // Print the sorted elements
            System.out.printf("%d", arr3.get(i).getYear());
            System.out.printf("%10d", arr3.get(i).getRefugees());
            System.out.println();
        }
        System.out.println();

        // Sort all the run time test arrays
        Collections.sort(t1);
        Collections.sort(t2);
        Collections.sort(t3);

        // Output the run time results after 100 simulations
        System.out.println("Median time spent for each sorting algorithm after 100 runs:");
        System.out.println("Collections sort: " + (t1.get(t1.size() / 2) + "ms"));
        System.out.println("Single threaded merge sort: " + (t2.get(t2.size() / 2) + "ms"));
        System.out.println("Multi-threaded merge sort: " + (t3.get(t3.size() / 2) + "ms"));
    }
}
