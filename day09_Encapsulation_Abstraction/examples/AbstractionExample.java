package day09_Encapsulation_Abstraction;

// Example 1: Using abstract class
abstract class Shape {
    // Abstract method (must be implemented by subclasses)
    public abstract double calculateArea();
    
    // Concrete methods (optional to override)
    public void draw() {
        System.out.println("Drawing a shape.");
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

// Example 2: Using interface
interface Drawable {
    void draw();
    default void getArea() {
        System.out.println("Calculating area...");
    }
}

// Example 3: Multiple interface implementation
interface Driveable {
    void start();
    void stop();
}

interface Honkable {
    void honk();
}

class Car implements Driveable, Honkable {
    @Override
    public void start() {
        System.out.println("Car is starting.");
    }
    
    @Override
    public void stop() {
        System.out.println("Car is stopping.");
    }
    
    @Override
    public void honk() {
        System.out.println("Car is honking.");
    }
}

// Example 4: Abstract class with concrete methods
abstract class Animal {
    protected String name;
    
    public Animal(String name) {
        this.name = name;
    }
    
    // Abstract method
    public abstract void makeSound();
    
    // Concrete method
    public void eat() {
        System.out.println(name + " is eating.");
    }
    
    // Concrete method
    public void sleep() {
        System.out.println(name + " is sleeping.");
    }
}

// Subclasses for abstract Animal class
class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof!");
    }
}

class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " says: Meow!");
    }
}

public class AbstractionExample {

    public static void main(String[] args) {
        System.out.println("=== Abstraction in Java ===\n");
        
        // Example 1: Using abstract class
        System.out.println("--- Example 1: Abstract Class ---");
        Shape circle = new Circle(5.0);
        Shape rectangle = new Rectangle(4.0, 6.0);
        
        circle.draw();
        System.out.println("Circle area: " + circle.calculateArea());
        
        rectangle.draw();
        System.out.println("Rectangle area: " + rectangle.calculateArea());
        
        // Example 2: Using interface
        System.out.println("\n--- Example 2: Interface ---");
        Drawable drawableCircle = new Circle(3.0);
        Drawable drawableRectangle = new Rectangle(2.0, 5.0);
        
        drawableCircle.draw();
        drawableCircle.getArea();
        
        drawableRectangle.draw();
        drawableRectangle.getArea();
        
        // Example 3: Multiple interface implementation
        System.out.println("\n--- Example 3: Multiple Interfaces ---");
        Car car = new Car();
        car.start();
        car.stop();
        car.honk();
        
        // Example 4: Abstract class with concrete methods
        System.out.println("\n--- Example 4: Abstract Class with Concrete Methods ---");
        Animal dog = new Dog("Buddy");
        dog.eat();       // Concrete method from abstract class
        dog.makeSound(); // Abstract method implemented in subclass
        dog.sleep();     // Concrete method from abstract class
        
        Animal cat = new Cat("Whiskers");
        cat.eat();
        cat.makeSound();
        cat.sleep();
    }
}