package day08_Inheritance_Polymorphism;

public class InheritanceTask {

    public static void main(String[] args) {
        System.out.println("=== Inheritance Task ===\n");
        
        // Task 1: Create parent and child classes
        System.out.println("--- Task 1: Create Parent and Child Classes ---");
        Animal vehicle = new Car("Toyota", 2020);
        vehicle.makeSound();
        vehicle.move();
        
        System.out.println("\n--- Task 2: Demonstrate Method Overriding ---");
        Shape square = new Rectangle(4.0, 4.0);
        square.display();
        System.out.println("Area of square: " + square.calculateArea());
        
        System.out.println("\n--- Task 3: Demonstrate Constructor Chaining ---");
        Dog pet = new Dog("Charlie", 2, "Bulldog");
        System.out.println("Pet info: Name = " + pet.getName() + ", Breed = " + pet.getBreed());
        pet.makeSound();
        pet.fetch();
    }
}

// Parent class for task 1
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
        this.model = model = "Unknown";
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " (" + model + ") honks!");
    }
}

// Abstract class for task 2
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

// Parent class for task 3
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