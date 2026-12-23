package day07_Object_Oriented_Programming;

import java.util.Arrays;

public class ArrayTasks {

    public static void main(String[] args) {
        System.out.println("=== Array Practice Tasks ===\n");

        // Task 1: Find the maximum and minimum in an array
        int[] numbers = {5, 2, 9, 1, 7};
        System.out.println("--- Task 1: Find Max/Min ---");
        int max = findMax(numbers);
        int min = findMin(numbers);
        System.out.println("Array: " + Arrays.toString(numbers));
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);

        // Task 2: Reverse an array
        System.out.println("\n--- Task 2: Reverse Array ---");
        int[] original = {1, 2, 3, 4, 5};
        int[] reversed = reverseArray(original);
        System.out.println("Original: " + Arrays.toString(original));
        System.out.println("Reversed: " + Arrays.toString(reversed));

        // Task 3: Find the sum of array elements
        System.out.println("\n--- Task 3: Array Sum ---");
        int[] values = {10, 20, 30, 40, 50};
        int sum = calculateSum(values);
        System.out.println("Array: " + Arrays.toString(values));
        System.out.println("Sum: " + sum);

        // Task 4: Check if an array is sorted
        System.out.println("\n--- Task 4: Check Sorted Array ---");
        int[] sorted = {1, 2, 3, 4, 5};
        int[] unsorted = {5, 3, 1, 2, 4};
        System.out.println("Sorted array? " + isSorted(sorted));
        System.out.println("Unsorted array? " + isSorted(unsorted));
    }

    // Method to find maximum element in array
    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    // Method to find minimum element in array
    public static int findMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }

    // Method to reverse an array
    public static int[] reverseArray(int[] arr) {
        int[] reversed = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            reversed[i] = arr[arr.length - 1 - i];
        }
        return reversed;
    }

    // Method to calculate sum of array elements
    public static int calculateSum(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    // Method to check if array is sorted in ascending order
    public static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) {
                return false;
            }
        }
        return true;
    }
}
