package assignment;

import java.util.Scanner;

/*
  Write a Java program that verifies a user's student status. 
  The program should ask for the user's Name, Student ID and their school email address. 
  If the email address ends with a valid educational domain (like ".edu"), confirm their student status and display their details. 
  Otherwise, inform them that the email is invalid for student verification.
*/
public class StudentStatusVerifier {
  public static void main(String[] args) {
    String studentName;
    String studentId;
    String studentEmail;
    
    try(Scanner input = new Scanner(System.in)){
      System.out.println("--- Student Verfication System ---");
      System.out.println();
      
      // Allow user to input their data
      System.out.print("Enter your full name: ");
      studentName = input.nextLine().trim();
      
      System.out.print("Enter your student ID: ");
      studentId = input.nextLine().trim();
      
      System.out.print("Enter your student email (must end in .edu.ng): ");
      studentEmail = input.nextLine().trim().toLowerCase();
      
      //Display Result
      System.out.println("\nVerifying details...");
      System.out.println("------------------------");
      
      //Validating the details: check if the ID is not empty and if the email ends with ".edu.ng"
      if(studentId.isEmpty()) {
        System.out.println("Validation Failed: Student ID cannot be empty");
      } 
      else if(studentEmail.endsWith(".edu.ng")) {
        System.out.println("Verification Successful.");
        System.out.println("Status\t\t: Confirmed Student");
        System.out.println("Student Name\t: "+ studentName);
        System.out.println("Student ID\t: "+ studentId);
        System.out.println("Registered Email\t: "+ studentEmail);
      }
      else {
        System.out.println("Verfication Failed: We could not confirm your student status.");
        System.out.println("Reason: A valid '.edu.ng' email address is required.");
      }
      
      // closing the scanner class
      input.close();
    }
  }
}
