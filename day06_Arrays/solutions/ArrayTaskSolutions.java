package day06_Arrays;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Solutions for the Day 06 Arrays tasks.
 * Each method corresponds to a task in tasks/ArrayTasks.md.
 */
public class ArrayTaskSolutions {

    public static void main(String[] args) {
        System.out.println("=== Day 06 Arrays – Task Solutions ===\n");

        task1DeclarationAndInitialization();
        task2Traversal();
        task3Searching();
        task4Sorting();
        task5MultiDimensionalArrays();
        task6UtilityOperations();
        task7BestPractices();
    }

    /* ---------------------------------------------------------------- */
    /* Task 1                                                           */
    /* ---------------------------------------------------------------- */

    private static void task1DeclarationAndInitialization() {
        System.out.println("--- Task 1: Declaration and Initialization ---");

        int[] ints = {10, 20, 30, 40, 50};

        double[] doubles = new double[4];
        doubles[0] = 5.5;
        doubles[1] = 6.5;
        doubles[2] = 7.5;
        doubles[3] = 8.5;

        String[] days = new String[3];
        days[0] = "Monday";
        days[1] = "Tuesday";
        days[2] = "Wednesday";

        printArray("int array", ints);
        printArray("double array", doubles);
        printArray("String array", days);
    }

    /* ---------------------------------------------------------------- */
    /* Task 2                                                           */
    /* ---------------------------------------------------------------- */

    private static void task2Traversal() {
        System.out.println("\n--- Task 2: Traversal ---");

        int[] numbers = {10, 20, 30, 40, 50};

        System.out.print("Index-based for loop: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        System.out.print("Enhanced for-each loop: ");
        for (int value : numbers) {
            System.out.print(value + " ");
        }
        System.out.println();

        int sum = 0;
        for (int value : numbers) {
            sum += value;
        }
        double average = (double) sum / numbers.length;
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
    }

    /* ---------------------------------------------------------------- */
    /* Task 3                                                           */
    /* ---------------------------------------------------------------- */

    private static void task3Searching() {
        System.out.println("\n--- Task 3: Searching ---");

        int[] data = {5, 12, 7, 3, 9, 15, 1};
        int target = 9;

        int linearIndex = linearSearch(data, target);
        System.out.println("Linear search for " + target + ": index = " + linearIndex);

        int[] sorted = Arrays.copyOf(data, data.length);
        Arrays.sort(sorted);
        System.out.print("Sorted array: ");
        printArray(" ", sorted);

        int binaryIndex = Arrays.binarySearch(sorted, target);
        System.out.println("Binary search for " + target + ": index = " + binaryIndex);

        int missingIndex = Arrays.binarySearch(sorted, 100);
        System.out.println("Binary search for 100 (not present): index = " + missingIndex);
    }

    /**
     * Linear search: returns the index of the first match or -1.
     */
    private static int linearSearch(int[] array, int target) {
        if (array == null) {
            return -1;
        }
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /* ---------------------------------------------------------------- */
    /* Task 4                                                           */
    /* ---------------------------------------------------------------- */

    private static void task4Sorting() {
        System.out.println("\n--- Task 4: Sorting ---");

        int[] numbers = {5, 1, 4, 2, 3};
        System.out.print("Before sort: ");
        printArray(" ", numbers);
        Arrays.sort(numbers);
        System.out.print("After ascending sort: ");
        printArray(" ", numbers);

        String[] names = {"Alice", "Bob", "Charlie", "Diana"};
        System.out.print("Before sort: ");
        printArray(" ", names);
        Arrays.sort(names, Comparator.reverseOrder());
        System.out.print("After descending sort: ");
        printArray(" ", names);
    }

    /* ---------------------------------------------------------------- */
    /* Task 5                                                           */
    /* ---------------------------------------------------------------- */

    private static void task5MultiDimensionalArrays() {
        System.out.println("\n--- Task 5: Multi-Dimensional Arrays ---");

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        System.out.println("3x3 Matrix:");
        int matrixSum = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
                matrixSum += matrix[i][j];
            }
            System.out.println();
        }
        System.out.println("Matrix sum: " + matrixSum);

        int[][] jagged = {
                {1, 2},
                {3, 4, 5, 6},
                {7, 8}
        };
        System.out.println("Jagged array:");
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                System.out.print(jagged[i][j] + " ");
            }
            System.out.println();
        }
    }

    /* ---------------------------------------------------------------- */
    /* Task 6                                                           */
    /* ---------------------------------------------------------------- */

    private static void task6UtilityOperations() {
        System.out.println("\n--- Task 6: Utility Operations ---");

        int[] source = {1, 2, 3, 4, 5};

        int[] copy = Arrays.copyOf(source, source.length);
        System.out.println("Arrays.copyOf: " + Arrays.toString(copy));

        int[] range = Arrays.copyOfRange(source, 1, 4);
        System.out.println("Arrays.copyOfRange (1..3): " + Arrays.toString(range));

        int[] filled = new int[4];
        Arrays.fill(filled, 7);
        System.out.println("Arrays.fill with 7: " + Arrays.toString(filled));

        System.out.println("Arrays.equals(source, copy): " + Arrays.equals(source, copy));

        int[][] nested = {{1, 2}, {3, 4}};
        System.out.println("Arrays.deepToString: " + Arrays.deepToString(nested));
    }

    /* ---------------------------------------------------------------- */
    /* Task 7                                                           */
    /* ---------------------------------------------------------------- */

    private static void task7BestPractices() {
        System.out.println("\n--- Task 7: Best Practices ---");

        // Null check
        int[] nullArray = null;
        if (nullArray == null) {
            System.out.println("Null array detected; skipping operation.");
        }

        // Bounds validation
        int[] values = {10, 20, 30};
        int index = 5;
        if (index >= 0 && index < values.length) {
            System.out.println("Value at index " + index + ": " + values[index]);
        } else {
            System.out.println("Index " + index + " out of bounds (0 - "
                    + (values.length - 1) + ").");
        }

        // Defensive copy
        int[] internal = {100, 200, 300};
        int[] safeCopy = Arrays.copyOf(internal, internal.length);
        System.out.println("Defensive copy: " + Arrays.toString(safeCopy));
    }

    /* ---------------------------------------------------------------- */
    /* Helper                                                           */
    /* ---------------------------------------------------------------- */

    private static void printArray(String label, int[] arr) {
        System.out.print(label + ": [");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    private static void printArray(String label, String[] arr) {
        System.out.print(label + ": [");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    private static void printArray(String label, double[] arr) {
        System.out.print(label + ": [");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
