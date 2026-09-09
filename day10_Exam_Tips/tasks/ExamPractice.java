package day10_Exam_Tips;

public class ExamPractice {

    public static void main(String[] args) {
        System.out.println("=== Exam Practice Questions ===\n");
        
        // Question 1: Arrays
        System.out.println("--- Question 1: Array Operations ---");
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println("Sum of array: " + sumArray(numbers));
        
        // Question 2: Inheritance
        System.out.println("\n--- Question 2: Inheritance ---");
        Animal animal = new Cat("Whiskers", 2, "Siamese");
        animal.makeSound();
        
        // Question 3: Polymorphism
        System.out.println("\n--- Question 3: Polymorphism ---");
        Shape[] shapes = {
            new Circle(5.0),
            new Rectangle(4.0, 6.0),
            new Triangle(3.0, 7.0)
        };
        for (Shape shape : shapes) {
            shape.display();
            System.out.println("Area: " + shape.calculateArea());
        }
        
        // Question 4: Encapsulation
        System.out.println("\n--- Question 4: Encapsulation ---");
        Student student = new Student("Alice", 20, "Computer Science");
        student.displayStudentInfo();
        
        // Question 5: Abstraction
        System.out.println("\n--- Question 5: Abstraction ---");
        Drawable drawable = new Circle(3.0);
        drawable.draw();
        drawable.getArea();
    }
    
    // Helper method
    public static int sumArray(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }
}

// Supporting classes
class Animal {
    protected String name;
    
    public Animal(String name) {
        this.name = name;
    }
    
    public void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

class Cat extends Animal {
    public Cat(String name, int age, String color) {
        super(name);
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " says: Meow!");
    }
}

abstract class Shape {
    public abstract double calculateArea();
    public void display() {
        System.out.println("Shape area calculation:");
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
    private double length, width;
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
    private double base, height;
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }
}

interface Drawable {
    void draw();
    default void getArea() {
        System.out.println("Calculating area...");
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
    
    public void displayStudentInfo() {
        System.out.println("Student: " + name + ", Age: " + age + ", Major: " + major);
    }
}