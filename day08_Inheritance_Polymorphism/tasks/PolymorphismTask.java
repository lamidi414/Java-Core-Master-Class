package day08_Inheritance_Polymorphism;

import java.util.Arrays;

public class PolymorphismTask {

    public static void main(String[] args) {
        System.out.println("=== Polymorphism Task ===\n");
        
        // Task 1: Method Overriding with Animal hierarchy
        System.out.println("--- Task 1: Animal Sound Hierarchy ---");
        Animal animal1 = new Dog("Buddy", 3, "Golden Retriever");
        Animal animal2 = new Cat("Whiskers", 2, "Gray");
        Animal animal3 = new Animal("Generic", 1);
        
        animal1.makeSound();
        animal2.makeSound();
        animal3.makeSound();
        
        System.out.println("\n--- Task 2: Geometric Shapes Array ---");
        Shape[] shapes = {
            new Circle(5.0),
            new Rectangle(4.0, 6.0),
            new Triangle(3.0, 7.0)
        };
        
        double totalArea = 0;
        for (Shape shape : shapes) {
            shape.display();
            double area = shape.calculateArea();
            totalArea += area;
            System.out.println("Area: " + area);
        }
        System.out.println("Total Area: " + totalArea);
        
        System.out.println("\n--- Task 3: Calculator Method Overloading ---");
        Calculator calc = new Calculator();
        System.out.println("Sum 5+3: " + calc.add(5, 3));
        System.out.println("Sum 5.5+3.5: " + calc.add(5.5, 3.5));
        System.out.println("Sum 1+2+3: " + calc.add(1, 2, 3));
    }
}

// Animal classes
class Animal {
    public void makeSound() {
        System.out.println("Generic animal sound");
    }
}

class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Woof! Woof!");
    }
}

class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Meow! Meow!");
    }
}

// Shape classes for geometric shapes
abstract class Shape {
    public abstract double calculateArea();
    public void display() {
        System.out.println("Calculating area:");
    }
}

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

// Calculator class with method overloading
class Calculator {
    public int add(int a, int b) {
        return a + b;
    }
    
    public double add(double a, double b) {
        return a + b;
    }
    
    public int add(int a, int b, int c) {
        return a + b + c;
    }
}