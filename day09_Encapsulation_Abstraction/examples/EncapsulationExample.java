package day09_Encapsulation_Abstraction;

public class EncapsulationExample {

    public static void main(String[] args) {
        System.out.println("=== Encapsulation in Java ===\n");
        
        // Create a Student object using encapsulated fields
        Student student = new Student("Alice", 20, "Computer Science");
        
        // Using getter methods to access data
        System.out.println("--- Accessing Student Data via Getters ---");
        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
        System.out.println("Major: " + student.getMajor());
        
        // Using setter methods to modify data
        System.out.println("\n--- Modifying Data via Setters ---");
        student.setName("Bob");
        student.setAge(22);
        student.setMajor("Software Engineering");
        
        System.out.println("Updated Name: " + student.getName());
        System.out.println("Updated Age: " + student.getAge());
        System.out.println("Updated Major: " + student.getMajor());
        
        // Validation through setter
        System.out.println("\n--- Setter with Validation ---");
        student.setAge(-5);  // Invalid age
        student.setAge(25);  // Valid age
        
        System.out.println("\n--- Using public methods on encapsulated object ---");
        student.displayStudentInfo();
        
        // BankAccount example
        System.out.println("\n--- BankAccount Encapsulation ---");
        BankAccount account = new BankAccount(12345, 1000.00);
        account.deposit(500.00);
        account.withdraw(200.00);
        System.out.println("Final balance: $" + account.getBalance());
        System.out.println("Account number: " + account.getAccountNumber());
    }
}

// Student class demonstrating encapsulation
class Student {
    // Private fields (data hiding)
    private String name;
    private int age;
    private String major;
    
    // Constructor
    public Student(String name, int age, String major) {
        this.name = name;
        this.age = age;
        this.major = major;
    }
    
    // Getter methods (accessors)
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    public String getMajor() {
        return major;
    }
    
    // Setter methods (mutators) with validation
    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }
    
    public void setAge(int age) {
        if (age > 0 && age < 100) {
            this.age = age;
        } else {
            System.out.println("Invalid age. Age must be between 1 and 99.");
        }
    }
    
    public void setMajor(String major) {
        if (major != null && !major.isEmpty()) {
            this.major = major;
        }
    }
    
    // Public method that uses private fields
    public void displayStudentInfo() {
        System.out.println("Student: " + name + ", Age: " + age + ", Major: " + major);
    }
}

// BankAccount class demonstrating encapsulation
class BankAccount {
    // Private fields
    private int accountNumber;
    private double balance;
    
    // Constructor
    public BankAccount(int accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }
    
    // Getter methods (only read access for critical fields)
    public int getAccountNumber() {
        return accountNumber;
    }
    
    public double getBalance() {
        return balance;
    }
    
    // Methods to modify balance (controlled access)
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        }
    }
    
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: $" + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }
}