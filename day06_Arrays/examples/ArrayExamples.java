package day06_Arrays;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Comprehensive examples demonstrating the use of Arrays in Java.
 * <p>
 * Topics covered:
 * <ul>
 *   <li>Array declaration and initialization</li>
 *   <li>Array traversal (index-based, enhanced for-loop)</li>
 *   <li>Searching (linear search, binary search)</li>
 *   <li>Sorting (natural order, custom order, parallel sort)</li>
 *   <li>Multi-dimensional and jagged arrays</li>
 *   <li>Utility operations (copy, fill, compare, convert to stream)</li>
 *   <li>Best practices (null checks, bounds checking, defensive copying)</li>
 * </ul>
 */
public class ArrayExamples {

    public static void main(String[] args) {
        System.out.println("=== Arrays in Java ===\n");

        declarationAndInitialization();
        traversalExamples();
        searchingExamples();
        sortingExamples();
        multiDimensionalAndJaggedArrays();
        utilityOperations();
        bestPractices();
    }

    /* ------------------------------------------------------------------ */
    /* Declaration and initialization                                     */
    /* ------------------------------------------------------------------ */

    /**
     * Demonstrates the different ways to declare and initialize arrays.
     */
    private static void declarationAndInitialization() {
        System.out.println("--- Declaration and Initialization ---");

        // 1. Declare and initialize with an array literal (size is inferred).
        int[] scores = {85, 92, 78, 90, 88};

        // 2. Declare first, then allocate with the `new` keyword.
        int[] temperatures;
        temperatures = new int[7];

        // 3. Declare and allocate in one statement, then assign elements.
        String[] days = new String[3];
        days[0] = "Monday";
        days[1] = "Tuesday";
        days[2] = "Wednesday";

        // 4. Anonymous array passed directly to a method.
        printArray("Scores", scores);
        printArray("Days", days);

        // Assign values to the allocated array.
        for (int i = 0; i < temperatures.length; i++) {
            temperatures[i] = 20 + i;
        }
        printArray("Temperatures", temperatures);
    }

    /* ------------------------------------------------------------------ */
    /* Traversal                                                          */
    /* ------------------------------------------------------------------ */

    /**
     * Demonstrates the common ways to traverse (iterate over) an array.
     */
    private static void traversalExamples() {
        System.out.println("\n--- Traversal ---");

        int[] numbers = {10, 20, 30, 40, 50};

        // Index-based for loop: use arr.length, never a hardcoded limit.
        System.out.print("Index-based loop: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        // Enhanced for-each loop: preferred for read-only traversal.
        System.out.print("Enhanced for-loop: ");
        for (int value : numbers) {
            System.out.print(value + " ");
        }
        System.out.println();

        // While loop: useful when you need manual index control.
        System.out.print("While loop: ");
        int index = 0;
        while (index < numbers.length) {
            System.out.print(numbers[index] + " ");
            index++;
        }
        System.out.println();
    }

    /* ------------------------------------------------------------------ */
    /* Searching                                                          */
    /* ------------------------------------------------------------------ */

    /**
     * Demonstrates linear search (works on any array) and binary search
     * (requires a sorted array).
     */
    private static void searchingExamples() {
        System.out.println("\n--- Searching ---");

        int[] data = {5, 12, 7, 3, 9, 15, 1};
        int target = 9;

        // Linear search: O(n), works on unsorted arrays.
        int linearIndex = linearSearch(data, target);
        System.out.println("Linear search for " + target + ": index = " + linearIndex);

        // Binary search: O(log n), only valid on a sorted array.
        int[] sorted = Arrays.copyOf(data, data.length);
        Arrays.sort(sorted);
        System.out.print("Sorted array: ");
        printArray(" ", sorted);

        int binaryIndex = Arrays.binarySearch(sorted, target);
        System.out.println("Binary search for " + target + " in sorted array: index = " + binaryIndex);

        // Searching for an element that does not exist.
        int missing = Arrays.binarySearch(sorted, 100);
        System.out.println("Binary search for 100 (not present): index = " + missing
                + " (negative value means 'not found')");
    }

    /**
     * Linear search implementation. Returns the index of the first match, or -1.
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

    /* ------------------------------------------------------------------ */
    /* Sorting                                                            */
    /* ------------------------------------------------------------------ */

    /**
     * Demonstrates sorting arrays of primitives and objects.
     */
    private static void sortingExamples() {
        System.out.println("\n--- Sorting ---");

        // Sorting primitives: ascending natural order.
        int[] nums = {5, 1, 4, 2, 3};
        Arrays.sort(nums);
        System.out.print("Sorted ints (ascending): ");
        printArray(" ", nums);

        // Sorting objects with a custom comparator (descending order).
        String[] names = {"Alice", "Bob", "Charlie", "Diana"};
        Arrays.sort(names, Comparator.reverseOrder());
        System.out.print("Sorted names (descending): ");
        printArray(" ", names);

        // Parallel sort for large arrays (uses Fork/Join framework).
        int[] large = {9, 3, 7, 1, 4, 6, 2, 8, 5, 0};
        Arrays.parallelSort(large);
        System.out.print("Parallel-sorted ints: ");
        printArray(" ", large);
    }

    /* ------------------------------------------------------------------ */
    /* Multi-dimensional and jagged arrays                                */
    /* ------------------------------------------------------------------ */

    /**
     * Demonstrates rectangular (matrix) and jagged (ragged) arrays.
     */
    private static void multiDimensionalAndJaggedArrays() {
        System.out.println("\n--- Multi-dimensional and Jagged Arrays ---");

        // Rectangular 2D array (matrix): fixed columns per row.
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        System.out.println("Matrix (3x3):");
        print2DArray(matrix);

        // Jagged array: each row may have a different length.
        int[][] jagged = {
                {1, 2},
                {3, 4, 5, 6},
                {7, 8}
        };
        System.out.println("Jagged array (varying row lengths):");
        for (int i = 0; i < jagged.length; i++) {
            // Use jagged[i].length, not a fixed column count.
            for (int j = 0; j < jagged[i].length; j++) {
                System.out.print(jagged[i][j] + " ");
            }
            System.out.println();
        }
    }

    /* ------------------------------------------------------------------ */
    /* Utility operations                                                 */
    /* ------------------------------------------------------------------ */

    /**
     * Demonstrates the java.util.Arrays utility methods.
     */
    private static void utilityOperations() {
        System.out.println("\n--- Utility Operations ---");

        int[] source = {1, 2, 3, 4, 5};

        // Arrays.copyOf: creates a new array (useful for resizing/defensive copy).
        int[] copy = Arrays.copyOf(source, source.length);
        System.out.println("Copy of source: " + Arrays.toString(copy));

        // Arrays.copyOfRange: copies a portion of the array.
        int[] range = Arrays.copyOfRange(source, 1, 4); // indices 1..3 inclusive
        System.out.println("Range copy (index 1 to 3): " + Arrays.toString(range));

        // System.arraycopy: copies elements between arrays (faster for large data).
        int[] destination = new int[5];
        System.arraycopy(source, 0, destination, 0, source.length);
        System.out.println("arraycopy result: " + Arrays.toString(destination));

        // Arrays.fill: assigns a single value to every element.
        int[] filled = new int[4];
        Arrays.fill(filled, 7);
        System.out.println("Filled array: " + Arrays.toString(filled));

        // Arrays.equals: compares two arrays element by element.
        System.out.println("source equals copy: " + Arrays.equals(source, copy));

        // Arrays.deepToString: prints nested arrays readably.
        int[][] matrix = {{1, 2}, {3, 4}};
        System.out.println("Deep toString: " + Arrays.deepToString(matrix));

        // Arrays.stream: converts an array to a stream for functional operations.
        int sum = Arrays.stream(source).sum();
        System.out.println("Sum via stream: " + sum);

        // Arrays.setAll: generates values using a generator function.
        int[] generated = new int[5];
        Arrays.setAll(generated, i -> (i + 1) * 10);
        System.out.println("Generated array (setAll): " + Arrays.toString(generated));
    }

    /* ------------------------------------------------------------------ */
    /* Best practices                                                     */
    /* ------------------------------------------------------------------ */

    /**
     * Demonstrates defensive coding practices when working with arrays.
     */
    private static void bestPractices() {
        System.out.println("\n--- Best Practices ---");

        // 1. Always check for null before operating on an array.
        int[] nullArray = null;
        if (nullArray == null) {
            System.out.println("Null array detected; skipping operation to avoid NullPointerException.");
        }

        // 2. Validate index bounds before accessing an element.
        int[] values = {10, 20, 30};
        int requestedIndex = 5;
        if (requestedIndex >= 0 && requestedIndex < values.length) {
            System.out.println("Value at index " + requestedIndex + ": " + values[requestedIndex]);
        } else {
            System.out.println("Index " + requestedIndex + " is out of bounds (0 - "
                    + (values.length - 1) + ").");
        }

        // 3. Prefer the enhanced for-loop when you only need to read elements.
        System.out.print("Read-only traversal (enhanced for-loop): ");
        for (int value : values) {
            System.out.print(value + " ");
        }
        System.out.println();

        // 4. Defensive copying: do not expose internal arrays directly.
        int[] internal = {100, 200, 300};
        int[] safeCopy = Arrays.copyOf(internal, internal.length);
        System.out.println("Defensive copy of internal array: " + Arrays.toString(safeCopy));

        // 5. Use Arrays.binarySearch only on sorted arrays.
        int[] sorted = {1, 3, 5, 7, 9};
        System.out.println("Binary search on sorted array for 5: "
                + Arrays.binarySearch(sorted, 5));
    }

    /* ------------------------------------------------------------------ */
    /* Helper methods                                                     */
    /* ------------------------------------------------------------------ */

    /**
     * Prints a one-dimensional array with a label.
     */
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

    /**
     * Prints a two-dimensional array row by row.
     */
    private static void print2DArray(int[][] matrix) {
        if (matrix == null) {
            return;
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
