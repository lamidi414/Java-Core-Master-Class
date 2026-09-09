package day09_Encapsulation_Abstraction;

public class AbstractionSolutions {

    public static void main(String[] args) {
        System.out.println("=== Abstraction Solutions ===\n");
        
        System.out.println("--- Solution for AbstractionTask ---");
        AbstractionTask task = new AbstractionTask();
        task.main(new String[0]);
        
        System.out.println("\n--- Additional Examples ---");
        
        // Example: Using abstract class with concrete methods
        Animal animal = new Dog("Max");
        animal.eat();
        animal.makeSound();
        animal.sleep();
        
        // Example: Using interface with default method
        Drawable drawable = new Circle(4.0);
        drawable.draw();
        drawable.getArea();
    }
}