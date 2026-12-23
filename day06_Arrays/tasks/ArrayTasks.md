# Day 06 – Arrays – Tasks

Attempt each task independently before reviewing the solutions in `solutions/`.

## Task 1: Array Declaration and Initialization
Create a program that:
1. Declares an `int` array and initializes it with the values `{10, 20, 30, 40, 50}` using an array literal.
2. Declares a `double` array of size 4 and assigns values `{5.5, 6.5, 7.5, 8.5}`.
3. Declares a `String` array of size 3 and assigns three day names.
4. Prints all three arrays using a helper method.

## Task 2: Array Traversal
Write a program that:
1. Traverses an integer array using an index-based `for` loop and prints each element.
2. Traverses the same array using the enhanced `for-each` loop.
3. Calculates and prints the sum and average of all elements.

## Task 3: Searching in an Array
Write a program that:
1. Implements a linear search method that returns the index of a target value or `-1` if not found.
2. Sorts an array and uses `Arrays.binarySearch` to find a target.
3. Handles the case where the target is not present.

## Task 4: Sorting Arrays
Write a program that:
1. Sorts an integer array in ascending order using `Arrays.sort`.
2. Sorts a string array in descending order using `Comparator.reverseOrder()`.
3. Prints the arrays before and after sorting.

## Task 5: Multi-Dimensional Arrays
Write a program that:
1. Creates a 3x3 matrix (2D array) and prints it row by row.
2. Creates a jagged array where each row has a different number of columns and prints it.
3. Calculates the sum of all elements in the matrix.

## Task 6: Array Utility Operations
Write a program that demonstrates:
1. `Arrays.copyOf` (defensive copy).
2. `Arrays.copyOfRange` (partial copy).
3. `Arrays.fill`.
4. `Arrays.equals` to compare two arrays.
5. `Arrays.toString` and `Arrays.deepToString`.

## Task 7: Best Practices
Write a program that demonstrates:
1. A null check before operating on an array.
2. Bounds validation before accessing an array index.
3. Defensive copying so internal arrays are not exposed directly.
