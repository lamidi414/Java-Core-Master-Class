package day05_Methods;

public class Methods {

    public static void main(String[] args) {
        System.out.println("=== Java Methods Examples ===\n");

        // Example 1: Calling a simple method
        System.out.println("--- Example 1: Simple Method ---");
        greetUser();

        // Example 2: Calling a method with parameters
        System.out.println("\n--- Example 2: Method with Parameters ---");
        addNumbers(10, 20);
        addNumbers(5, 7);

        // Example 3: Calling a method that returns a value
        System.out.println("\n--- Example 3: Method that Returns a Value ---");
        int result = multiply(6, 7);
        System.out.println("The multiplication result is: " + result);

        // Example 4: Using a method with a return value in an expression
        System.out.println("\n--- Example 4: Return Value in Expression ---");
        int sum = 0;
        for (int i = 1; i <= 5; i++) {
            sum = sum + square(i);
        }
        System.out.println("Sum of squares from 1 to 5 is: " + sum);

        // Example 5: Method with a boolean return type
        System.out.println("\n--- Example 5: Boolean Return Method ---");
        boolean isEven = isEvenNumber(8);
        System.out.println("Is 8 even? " + isEven);
        isEven = isEvenNumber(9);
        System.out.println("Is 9 even? " + isEven);
    }

    // A simple method with no parameters and no return value
    public static void greetUser() {
        System.out.println("Hello! Welcome to the Java Methods lesson.");
    }

    // A method that takes two integer parameters and prints their sum
    public static void addNumbers(int a, int b) {
        int sum = a + b;
        System.out.println("The sum of " + a + " and " + b + " is: " + sum);
    }

    // A method that takes two integers and returns their product
    public static int multiply(int a, int b) {
        return a * b;
    }

    // A method that returns the square of a number
    public static int square(int number) {
        return number * number;
    }

    // A method that checks if a number is even and returns a boolean
    public static boolean isEvenNumber(int number) {
        if (number % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }
}
