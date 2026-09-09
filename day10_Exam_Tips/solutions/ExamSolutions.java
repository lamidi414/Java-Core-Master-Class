package day10_Exam_Tips;

import java.util.Arrays;

public class ExamSolutions {

    public static void main(String[] args) {
        System.out.println("=== Exam Solutions ===\n");
        
        System.out.println("--- Solution for Exam Practice ---");
        ExamPractice practice = new ExamPractice();
        practice.main(new String[0]);
        
        System.out.println("\n--- Additional Solutions ---");
        
        // Solution: Array sum
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println("Array sum: " + calculateSum(numbers));
        
        // Solution: Polymorphism demonstration
        Animal pet = new Dog("Max", 4, "Labrador");
        pet.makeSound(); // Runtime polymorphism
        
        // Solution: Encapsulation with validation
        Student student = new Student("Bob", 21, "Mathematics");
        student.setAge(22); // Valid
        student.setAge(-5); // Invalid, should be rejected
        System.out.println("Student age: " + student.getAge());
    }
    
    // Method to calculate sum of array
    public static int calculateSum(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }
}

// Supporting classes
class Animal {
    public void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Dog barks: Woof! Woof!");
    }
}

class Student {
    private String name;
    private int age;
    private String major;
    
    public Student(String name, int age, String major) {
        this.name = name;
        this.age = age;
        this.major = major;
    }
    
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getMajor() { return major; }
    
    public void setAge(int age) {
        if (age > 0 && age < 100) {
            this.age = age;
        } else {
            System.out.println("Invalid age. Age must be between 1 and 99.");
        }
    }
}