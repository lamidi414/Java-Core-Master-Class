package day07_Object_Oriented_Programming;

public class Array {

    public static void main(String[] args) {
        System.out.println("=== Arrays in Java ===\n");

        // Example 1: Single-dimensional array
        System.out.println("--- Example 1: Single-dimensional Array ---");
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("Original array: ");
        printArray(numbers);

        // Modify array elements
        numbers[0] = 15;
        numbers[1] = 25;
        System.out.println("Modified array: ");
        printArray(numbers);

        // Example 2: Multi-dimensional array
        System.out.println("\n--- Example 2: Multi-dimensional Array ---");
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("Matrix:");
        print2DArray(matrix);

        // Example 3: Using enhanced for loop
        System.out.println("\n--- Example 3: Enhanced for Loop ---");
        System.out.println("Using enhanced for loop:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Example 4: Array length and methods
        System.out.println("\n--- Example 4: Array Properties ---");
        System.out.println("Array length: " + numbers.length);
        System.out.println("First element: " + numbers[0]);
        System.out.println("Last element: " + numbers[numbers.length - 1]);
    }

    // Method to print single-dimensional array
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Method to print 2D array
    public static void print2DArray(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
