package day07_Object_Oriented_Programming;

import java.util.Arrays;

public class ArraySolutions {

    public static void main(String[] args) {
        System.out.println("=== Array Solutions ===\n");

        // Solution for ArrayTasks.java
        System.out.println("--- Solution for Array Practice Tasks ---");
        int[] numbers = {5, 2, 9, 1, 7};
        System.out.println("Task 1 - Max: " + findMax(numbers) + ", Min: " + findMin(numbers));

        int[] original = {1, 2, 3, 4, 5};
        System.out.println("Task 2 - Reversed: " + Arrays.toString(reverseArray(original)));

        int[] values = {10, 20, 30, 40, 50};
        System.out.println("Task 3 - Sum: " + calculateSum(values));

        int[] sorted = {1, 2, 3, 4, 5};
        int[] unsorted = {5, 3, 1, 2, 4};
        System.out.println("Task 4 - Sorted? " + isSorted(sorted) + ", " + isSorted(unsorted));

        // Additional array concepts
        System.out.println("\n--- Additional Array Concepts ---");
        multiDimensionalArrayDemo();
        arrayCopyingDemo();
        arraySearchDemo();
    }

    // Copy methods from ArrayTasks
    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
        }
        return max;
    }

    public static int findMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) min = arr[i];
        }
        return min;
    }

    public static int[] reverseArray(int[] arr) {
        int[] reversed = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            reversed[i] = arr[arr.length - 1 - i];
        }
        return reversed;
    }

    public static int calculateSum(int[] arr) {
        int sum = 0;
        for (int num : arr) sum += num;
        return sum;
    }

    public static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) return false;
        }
        return true;
    }

    // Additional concepts
    public static void multiDimensionalArrayDemo() {
        System.out.println("\n--- Multi-dimensional Array Demo ---");
        int[][] matrix = {{1, 2}, {3, 4}, {5, 6}};
        System.out.println("2D Array:");
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }

    public static void arrayCopyingDemo() {
        System.out.println("\n--- Array Copying Demo ---");
        int[] source = {1, 2, 3, 4, 5};
        int[] copy = source.clone();
        System.out.println("Original: " + Arrays.toString(source));
        System.out.println("Copy: " + Arrays.toString(copy));
    }

    public static void arraySearchDemo() {
        System.out.println("\n--- Array Search Demo ---");
        int[] data = {10, 20, 30, 40, 50};
        int target = 30;
        boolean found = false;
        for (int num : data) {
            if (num == target) {
                found = true;
                break;
            }
        }
        System.out.println("Searching for " + target + ": " + (found ? "Found" : "Not found"));
    }
}
