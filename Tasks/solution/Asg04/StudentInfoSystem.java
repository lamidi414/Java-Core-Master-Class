package assignment;
 import java.util.Scanner;

public class StudentInfoSystem {

  /* 
    A modified program to collect and display student information.
   */

  public static void main(String[] args) {
    //Variable Declaration
    String name;
    int level;
    String levelInput;
    String department;
    String numericPart;
    String status;

    // Ask for student information
    try (Scanner input = new Scanner(System.in)) {
      // Ask for student information
      System.out.print("Enter Student Name: ");
      name = input.nextLine();
      
      System.out.print("Enter Level (e.g., 200, 200L, 200 Level): ");
        levelInput = input.nextLine();
      
      System.out.print("Enter Department: ");
       department = input.nextLine();
      
      // Extract numeric part of the level
       numericPart = levelInput.replaceAll("[^0-9]",
        "");
      
      // Convert extracted number to integer
       level = Integer.parseInt(numericPart);
      
      // Determine student status
      if (level >= 400) {
        status = "Graduating Student";
      } else {
        status = "Returning Student";
      }
      
      // Display student information
      System.out.println("=================================");
      System.out.println("        STUDENT INFORMATION");
      System.out.println("=================================");
      System.out.println("Student Name\t: " + name);
      System.out.println("Department\t\t: " + department);
      System.out.println("Level\t\t\t: " + levelInput);
      System.out.println("Status\t\t\t: " + status);
      System.out.println("=================================");
    }
  }
}
