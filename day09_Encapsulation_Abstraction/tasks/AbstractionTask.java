package day09_Encapsulation_Abstraction;

public class AbstractionTask {

    public static void main(String[] args) {
        System.out.println("=== Abstraction Task ===\n");
        
        // Task 1: Create an abstract class for geometric shapes
        System.out.println("--- Task 1: Abstract Shape Class ---");
        Shape circle = new Circle(5.0);
        Shape rectangle = new Rectangle(4.0, 6.0);
        
        circle.draw();
        System.out.println("Circle area: " + circle.calculateArea());
        
        rectangle.draw();
        System.out.println("Rectangle area: " + rectangle.calculateArea());
        
        // Task 2: Create an interface for drawing
        System.out.println("\n--- Task 2: Drawable Interface ---");
        Drawable drawableCircle = new Circle(3.0);
        Drawable drawableRectangle = new Rectangle(2.0, 5.0);
        
        drawableCircle.draw();
        drawableCircle.getArea();
        
        drawableRectangle.draw();
        drawableRectangle.getArea();
        
        // Task 3: Create an abstract class for animals
        System.out.println("\n--- Task 3: Abstract Animal Class ---");
        Animal dog = new Dog("Buddy");
        dog.eat();
        dog.makeSound();
        dog.sleep();
        
        Animal cat = new Cat("Whiskers");
        cat.eat();
        cat.makeSound();
        cat.sleep();
    }
}

// Abstract class for geometric shapes
abstract class Shape {
    public abstract double calculateArea();
    
    public void draw() {
        System.out.println("Drawing a shape.");
    }
}

// Circle class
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

// Rectangle class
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

// Interface for drawing
interface Drawable {
    void draw();
    
    default void getArea() {
        System.out.println("Calculating area...");
    }
}

// Abstract class for animals
abstract class Animal {
    protected String name;
    
    public Animal(String name) {
        this.name = name;
    }
    
    public abstract void makeSound();
    
    public void eat() {
        System.out.println(name + " is eating.");
    }
    
    public void sleep() {
        System.out.println(name + " is sleeping.");
    }
}

// Dog class
class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof!");
    }
}

// Cat class
class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " says: Meow!");
    }
}