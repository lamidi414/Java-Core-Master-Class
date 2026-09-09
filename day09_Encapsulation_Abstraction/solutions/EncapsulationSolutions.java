package day09_Encapsulation_Abstraction;

import java.util.Arrays;

public class EncapsulationSolutions {

    public static void main(String[] args) {
        System.out.println("=== Encapsulation Solutions ===\n");
        
        // Solution for EncapsulationTask.java
        System.out.println("--- Solution for Encapsulation Task ---");
        EncapsulationTask task = new EncapsulationTask();
        task.main(new String[0]);
        
        System.out.println("\n--- Additional Examples ---");
        
        // Example: Validation through encapsulation
        BankAccount acc = new BankAccount("12345-678", 500.00);
        acc.deposit(200.00);
        acc.withdraw(100.00);
        System.out.println("Final balance: $" + acc.getBalance());
        
        // Example: Using private fields with public methods
        StringProcessor processor = new StringProcessor("Hello World");
        System.out.println("Original: " + processor.getText());
        System.out.println("Reversed: " + processor.reverse());
        System.out.println("Uppercase: " + processor.toUpperCase());
    }
}

// Helper class for additional example
class StringProcessor {
    private String text;
    
    public StringProcessor(String text) {
        this.text = text;
    }
    
    public String getText() {
        return text;
    }
    
    public void setText(String text) {
        if (text != null && !text.isEmpty()) {
            this.text = text;
        }
    }
    
    public String reverse() {
        StringBuilder sb = new StringBuilder(text);
        return sb.reverse().toString();
    }
    
    public String toUpperCase() {
        return text.toUpperCase();
    }
}

// BankAccount for additional example
class BankAccount {
    private String accountNumber;
    private double balance;
    
    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
}