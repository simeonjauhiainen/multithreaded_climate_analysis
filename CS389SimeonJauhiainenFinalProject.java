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

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs389simeonjauhiainenfinalproject;

/**
 *
 * @author simeo
 */
public class Data {

    // Instance variables
    private int year;
    private int refugees;

    /**
     * I: Year and refugees (columns)
     * P: Assign passed values to instance variables
     * O: N/A
     * @param year
     * @param refugees 
     */
    // Constructor
    public Data(int year, int refugees) {
        this.year = year;
        this.refugees = refugees;
    }

    /**
     * I: N/A
     * P: Retrieve year
     * O: Year
     * @return 
     */
    // Returns year
    public int getYear(){
        return year;
    }
    
    /**
     * I: N/A
     * P: Retrieve refugees
     * O: Refugees
     * @return 
     */
    public int getRefugees(){
        return refugees;
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs389simeonjauhiainenfinalproject;

import java.util.*;
import java.util.concurrent.*;

/**
 *
 * @author simeo
 */
public class MergeSort {

    private static final int MAX_THREADS = Runtime.getRuntime().availableProcessors(); // Get and assign available processors
    private static final Object printLock = new Object(); // Lock object for synchronized printing

    // Custom Thread class with constructors
    private static class SortThreads extends RecursiveAction {

        // Attributes
        private final ArrayList<Data> array;
        private final int begin, end;

        /**
         * I: Data arraylist, begin and end of arraylist 
         * P: Assign passed elements to attributes 
         * O: N/A
         * @param array
         * @param begin
         * @param end
         */
        SortThreads(ArrayList<Data> array, int begin, int end) { // Constructor of inner class
            this.array = array;
            this.begin = begin;
            this.end = end;
        }

        /**
         * I: N/A 
         * P: Run the merge sort method on multiple threads 
         * O: N/A
         */
        // Will run merge sort on multiple threads
        @Override
        protected void compute() {
            synchronized (printLock) {
                int mid = (begin + end) / 2;
                printArray("Splitting array", array, begin, mid);
            }
            if (begin < end) {
                synchronized (printLock) {
                    System.out.println("Executing thread: " + Thread.currentThread().getName() + " (ID: " + Thread.currentThread().getId() + ")");
                }
                int mid = (begin + end) / 2;
                SortThreads leftTask = new SortThreads(array, begin, mid);
                SortThreads rightTask = new SortThreads(array, mid + 1, end);
                invokeAll(leftTask, rightTask); // Invoke both tasks 
                synchronized (printLock) {
                    printArray("Merging array", array, begin, mid);
                    printArray("Merging array", array, mid + 1, end);
                    merge(array, begin, mid, end); // Merge the results 
                }
            }
        }

        /**
         * I: Operation, data arraylist, begin, end
         * P: Repeat retrieve elements from the data object
         * O: Operation that was done along with the corresponding sub arraylist and its elements
         * @param description
         * @param array
         * @param begin
         * @param end 
         */
        // Print the sub arraylist
        private void printArray(String description, ArrayList<Data> array, int begin, int end) {
            System.out.print(description + " [" + begin + " to " + end + "]: ");
            for (int i = begin; i <= end; i++) {
                System.out.printf("%10s", array.get(i).getRefugees());
            }
            System.out.println();
        }
    }

    /**
     * I: Data arraylist 
     * P: Invoke the threads on the computer 
     * O: N/A
     * @param array
     */
    // Perform multi-threaded merge sort
    public static void threadedSort(ArrayList<Data> array) {
        ForkJoinPool pool = new ForkJoinPool(MAX_THREADS); // Object to create threads to be processed concurrently
        pool.invoke(new SortThreads(array, 0, array.size() - 1)); // Involke the sort threads algorithm
    }

    /**
     * I: Data arraylist, begin, end 
     * P: Sorting by merge sort 
     * O: Intermediate steps of merge sort
     * @param array
     * @param begin
     * @param end
     */
    // Typical recursive merge sort
    public static void mergeSort(ArrayList<Data> array, int begin, int end) {
        // Printing the split of the arraylist
        System.out.print("Spliting array " + " [" + begin + " to " + end + "]: ");
        for (int i = begin; i <= end; i++) {
            System.out.printf("%10s", array.get(i).getRefugees());
        }
        System.out.println();
        
        if (begin < end) { // Base case
            int mid = (begin + end) / 2; // Calculates the mid point of the array list
            mergeSort(array, begin, mid); // Call to sort the left sub arraylist
            mergeSort(array, mid + 1, end); // Call to sort the right sub arraylist
            merge(array, begin, mid, end); // Merge the left and right sub arraylists

            // Printing the merger of the arraylist
            System.out.print("Merging array " + " [" + begin + " to " + end + "]: ");
            for (int i = begin; i <= end; i++) {
                System.out.printf("%10s", array.get(i).getRefugees());
            }
            System.out.println();
        }
    }

    /**
     * I: Data arraylist, begin, mid, end 
     * P: Merge arraylists together for merge
     * sort in sorted order 
     * O: N/A
     * @param array
     * @param begin
     * @param mid
     * @param end
     */
    //Typical 2-way merge
    public static void merge(ArrayList<Data> array, int begin, int mid, int end) {
        int leftSize = mid - begin + 1; // Left sub arraylist size
        int rightSize = end - mid; // Right sub arraylist size

        // Initialize left and right sub arraylists
        ArrayList<Data> leftArray = new ArrayList();
        ArrayList<Data> rightArray = new ArrayList();

        // Add objects to left sub arraylists
        for (int i = 0; i < leftSize; i++) {
            leftArray.add(array.get(begin + i));
        }

        // Add objects to right ub arraylists
        for (int j = 0; j < rightSize; j++) {
            rightArray.add(array.get(mid + 1 + j));
        }

        int i = 0, j = 0;
        int k = begin; // Set to begin index

        // Add elements from first half or second half based on whichever is lower, do until one of the list is exhausted and no more direct one-to-one comparison could be made
        while (i < leftSize && j < rightSize) {
            if (leftArray.get(i).getRefugees() <= rightArray.get(j).getRefugees()) { // Compare left arraylist element to right arraylist element
                array.set(k, leftArray.get(i)); // Sort of the array
                i++;
            } else {
                array.set(k, rightArray.get(j)); // Sort of the array
                j++;
            }
            k++; // Change where the placement of the element in each subarray will be
        }

        // Add remaining elements to array from first half that are left over
        while (i < leftSize) {
            array.set(k, leftArray.get(i));
            i++;
            k++;
        }

        // Add remaining elements to array from second half that are left over
        while (j < rightSize) {
            array.set(k, rightArray.get(j));
            j++;
            k++;
        }
    }
}
