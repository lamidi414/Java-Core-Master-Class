package day08_Inheritance_Polymorphism;

// Abstract class demonstrating polymorphism
abstract class Shape {
    // Abstract method that must be implemented by subclasses
    public abstract double calculateArea();
    
    // Concrete method common to all shapes
    public void display() {
        System.out.println("Shape area calculation:");
    }
}

// Concrete subclass 1: Circle
class Circle extends Shape {
    private double radius;
    
    public Circle(double radius) {
        this.radius = radius;
    }
    
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

// Concrete subclass 2: Rectangle
class Rectangle extends Shape {
    private double length;
    private double width;
    
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    
    @Override
    public double calculateArea() {
        return length * width;
    }
}

// Concrete subclass 3: Triangle
class Triangle extends Shape {
    private double base;
    private double height;
    
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    
    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }
}

public class polymorphism {

    public static void main(String[] args) {
        System.out.println("=== Polymorphism in Java ===\n");
        
        // Create different shape objects
        Shape circle = new Circle(5.0);
        Shape rectangle = new Rectangle(4.0, 5.0);
        Shape triangle = new Triangle(3.0, 6.0);
        
        // Store references in a Shape array and use polymorphism
        Shape[] shapes = {circle, rectangle, triangle};
        
        System.out.println("--- Polymorphic Behavior ---");
        for (Shape shape : shapes) {
            shape.display();
            System.out.println("Area: " + shape.calculateArea());
            System.out.println();
        }
        
        // Example: Method overloading (compile-time polymorphism)
        System.out.println("--- Method Overloading (Compile-time Polymorphism) ---");
        Calculator calc = new Calculator();
        System.out.println("Add 10 + 20: " + calc.add(10, 20));
        System.out.println("Add 10.5 + 20.3: " + calc.add(10.5, 20.3));
        System.out.println("Add 10 + 20 + 30: " + calc.add(10, 20, 30));
        
        // Example: Method overriding (runtime polymorphism)
        System.out.println("\n--- Method Overriding (Runtime Polymorphism) ---");
        Animal animal = new Dog("Buddy", 3, "Golden Retriever");
        animal.makeSound(); // Dog's version due to runtime polymorphism
    }
}

// Simple calculator class demonstrating method overloading
class Calculator {
    // Method with two int parameters
    public int add(int a, int b) {
        return a + b;
    }
    
    // Method with two double parameters
    public double add(double a, double b) {
        return a + b;
    }
    
    // Method with three int parameters
    public int add(int a, int b, int c) {
        return a + b + c;
    }
}

// Generic Animal class used for polymorphism demonstration
class Animal {
    public void makeSound() {
        System.out.println("Animal makes a generic sound");
    }
}

// Dog class extends Animal
class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Dog barks: Woof! Woof!");
    }
}