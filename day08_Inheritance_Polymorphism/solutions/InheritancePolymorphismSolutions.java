package day08_Inheritance_Polymorphism;

import java.util.Arrays;

public class InheritancePolymorphismSolutions {

    public static void main(String[] args) {
        System.out.println("=== Inheritance & Polymorphism Solutions ===\n");
        
        System.out.println("--- Solution for InheritanceTask ---");
        InheritanceTask task = new InheritanceTask();
        task.main(new String[0]);
        
        System.out.println("\n--- Solution for PolymorphismTask ---");
        PolymorphismTask polyTask = new PolymorphismTask();
        polyTask.main(new String[0]);
        
        System.out.println("\n--- Additional Examples ---");
        additionalExamples();
    }
    
    public static void additionalExamples() {
        System.out.println("Runtime Polymorphism in Action:");
        Animal[] pets = {
            new Dog("Buddy", 3, "Labrador"),
            new Cat("Whiskers", 2, "Siamese"),
            new Animal("Generic", 1)
        };
        
        for (Animal pet : pets) {
            pet.makeSound();
        }
        
        System.out.println("\nMethod Overloading Example:");
        Calculator calc = new Calculator();
        System.out.println("calc.add(2, 3) = " + calc.add(2, 3));
        System.out.println("calc.add(2.5, 3.5) = " + calc.add(2.5, 3.5));
        System.out.println("calc.add(1, 2, 3) = " + calc.add(1, 2, 3));
    }
}

// Original task classes (for reference)
class Animal {
    protected String name;
    protected int year;
    
    public Animal(String name, int year) {
        this.name = name;
        this.year = year;
    }
    
    public void makeSound() {
        System.out.println(name + " makes a sound.");
    }
    
    public void move() {
        System.out.println(name + " is moving.");
    }
}

class Car extends Animal {
    private String model;
    
    public Car(String name, int year) {
        super(name, year);
        this.model = "Unknown";
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " (" + model + ") honks!");
    }
}

abstract class Shape {
    public abstract double calculateArea();
    public void display() {
        System.out.println("Shape area:");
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

class AnimalBasic {
    protected String name;
    protected int age;
    
    public AnimalBasic(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Dog extends AnimalBasic {
    private String breed;
    
    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }
    
    public void makeSound() {
        System.out.println(name + " barks!");
    }
    
    public void fetch() {
        System.out.println(name + " fetches!");
    }
}

// Polymorphism task classes
class DogAnimal {
    public void makeSound() {
        System.out.println("Woof! Woof!");
    }
}

class CatAnimal {
    public void makeSound() {
        System.out.println("Meow! Meow!");
    }
}

class AnimalGeneric {
    public void makeSound() {
        System.out.println("Generic animal sound");
    }
}

class CircleShape {
    private double radius;
    
    public CircleShape(double radius) {
        this.radius = radius;
    }
    
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
    
    public void display() {
        System.out.println("Circle area:");
    }
}

class RectangleShape {
    private double length;
    private double width;
    
    public RectangleShape(double length, double width) {
        this.length = length;
        this.width = width;
    }
    
    public double calculateArea() {
        return length * width;
    }
    
    public void display() {
        System.out.println("Rectangle area:");
    }
}

class TriangleShape {
    private double base;
    private double height;
    
    public TriangleShape(double base, double height) {
        this.base = base;
        this.height = height;
    }
    
    public double calculateArea() {
        return 0.5 * base * height;
    }
    
    public void display() {
        System.out.println("Triangle area:");
    }
}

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