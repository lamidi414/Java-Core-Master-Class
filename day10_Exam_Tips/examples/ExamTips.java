package day10_Exam_Tips;

public class ExamTips {

    public static void main(String[] args) {
        System.out.println("=== Day 10 - Exam Tips & Practice ===\n");
        
        System.out.println("--- Exam Preparation Tips ---");
        System.out.println("1. Review all OOP concepts: Inheritance, Polymorphism, Encapsulation, Abstraction");
        System.out.println("2. Practice array manipulation and multi-dimensional arrays");
        System.out.println("3. Understand method overloading and overriding");
        System.out.println("4. Know how to use abstract classes and interfaces");
        System.out.println("5. Practice exception handling and file I/O");
        System.out.println("6. Review control flow: if/else, switch, for, while, do-while");
        System.out.println("7. Understand Scanner class for user input");
        System.out.println("8. Practice debugging and testing your code");
        
        System.out.println("\n--- Sample Exam Question ---");
        // Question: What is the output of the following code?
        Animal animal = new Dog("Buddy", 3, "Labrador");
        animal.makeSound(); // What sound will be printed?
        
        System.out.println("\n--- Exam Resources ---");
        System.out.println("For more practice questions, see: exams-expected-questions/");
        System.out.println("See README.md for full course roadmap.");
    }
}

// Classes for exam question demonstration
class Animal {
    protected String name;
    
    public Animal(String name) {
        this.name = name;
    }
    
    public void makeSound() {
        System.out.println("Animal makes a generic sound");
    }
}

class Dog extends Animal {
    public Dog(String name, int age, String breed) {
        super(name);
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " barks: Woof! Woof!");
    }
}