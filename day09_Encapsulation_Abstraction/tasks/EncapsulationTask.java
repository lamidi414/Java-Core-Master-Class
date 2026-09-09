package day09_Encapsulation_Abstraction;

public class EncapsulationTask {

    public static void main(String[] args) {
        System.out.println("=== Encapsulation Task ===\n");
        
        // Task 1: Create an Employee class with encapsulated fields
        System.out.println("--- Task 1: Employee Encapsulation ---");
        Employee emp1 = new Employee("John Doe", 30, "Engineering");
        System.out.println("Initial Name: " + emp1.getName());
        System.out.println("Initial Department: " + emp1.getDepartment());
        
        emp1.setDepartment("Marketing");
        System.out.println("Updated Department: " + emp1.getDepartment());
        
        emp1.setSalary(-1000);  // Should be rejected
        System.out.println("Salary after invalid input: " + emp1.getSalary());
        
        emp1.setSalary(75000);  // Valid salary
        System.out.println("Updated Salary: " + emp1.getSalary());
        
        // Task 2: Create a Rectangle class with encapsulation
        System.out.println("\n--- Task 2: Rectangle Encapsulation ---");
        Rectangle rect = new Rectangle(5.0, 3.0);
        System.out.println("Rectangle dimensions: " + rect.getWidth() + " x " + rect.getHeight());
        System.out.println("Area: " + rect.calculateArea());
        
        // Test invalid dimensions
        rect.setWidth(-2.0);
        System.out.println("Width after invalid input: " + rect.getWidth());
        
        rect.setHeight(4.0);
        System.out.println("Height after valid input: " + rect.getHeight());
        System.out.println("New Area: " + rect.calculateArea());
    }
}

// Employee class with encapsulation
class Employee {
    private String name;
    private String department;
    private double salary;
    
    public Employee(String name, int age, String department) {
        this.name = name;
        this.department = department;
    }
    
    public String getName() {
        return name;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        if (department != null && !department.isEmpty()) {
            this.department = department;
        }
    }
    
    public double getSalary() {
        return salary;
    }
    
    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        }
    }
}

// Rectangle class with encapsulation
class Rectangle {
    private double width;
    private double height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    public double getWidth() {
        return width;
    }
    
    public double getHeight() {
        return height;
    }
    
    public void setWidth(double width) {
        if (width > 0) {
            this.width = width;
        }
    }
    
    public void setHeight(double height) {
        if (height > 0) {
            this.height = height;
        }
    }
    
    public double calculateArea() {
        return width * height;
    }
}