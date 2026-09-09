# Assignment 04

## Student Information System

> **from assignment 1 modified**

### Objective
The objective of this lab is to help students practice:

- Taking user input using the **Scanner class**
- Handling **string input with different formats**
- Using **conditional statements (if/else)**
- Performing **basic string processing**
- Producing **well-formatted console output**

---

# Task Description

Create a Java program called **StudentInfoSystem** that collects student details from the user and displays a structured student profile.

Your program should ask the user to enter the following information:

1. Student Name
2. Student Level
3. Department

---

# Level Input Requirement

The program must allow flexible input for the **level** field.

Users should be able to enter values such as:
- 100
- 100L
- 100 Level
- 200
- 200L
- 200 level


Your program must extract the **numeric level value** from the input.

Example:

| User Input | Extracted Level |
|------------|----------------|
| 200L | 200 |
| 200 Level | 200 |
| 300 | 300 |

Hint: Use **string processing** to remove non-numeric characters.

---

# Student Status Rule

Based on the student level, determine the student's academic status.

| Level Range | Status |
|-------------|-------|
| 100  | Fresh Student |
| 200 – 300 | Returning Student |
| 400 - 500 | Graduating Student |

Example:

- Level **100** → Fresh Student  
- Level **200** → Returning Student  
- Level **300** → Returning Student  
- Level **400** → Graduating Student  

---

# Program Requirements

Your program must:

1. Import the **Scanner class**
2. Ask the user for:
   - Student Name
   - Level
   - Department
3. Accept **different level formats**
4. Extract the **numeric value from the level input**
5. Determine the **student status**
6. Display a **well-formatted student information report**

---

# Sample Program Execution
```text
Enter Student Name: Aisha Bello
Enter Level (e.g., 200, 200L, 200 Level): 200L
Enter Department: Computer Science

```


### Output
```text
=================================
STUDENT INFORMATION
Student Name : Aisha Bello
Department : Computer Science
Level : 200L
Status : Returning Student
```

---

# Another Example
```text
=================================
STUDENT INFORMATION
Student Name : Musa Ibrahim
Department : Software Engineering
Level : 400 Level
Status : Graduating Student
```


---

# Implementation Hints

Students may follow these steps:

### 1. Import Scanner

```java
import java.util.Scanner;
```

### 2. Create a Scanner Object
```java
Scanner input = new Scanner(System.in);
```

### 3. Collect Inputs
```java
String name;
String levelInput;
String department;
```

### 4. Extract Numbers from Level Input
```java
levelInput.replaceAll("[^0-9]", "");
```

### 5. Convert the Result to an Integer
```java
Integer.parseInt()
```

### Use Conditional Logic
```java
If level == 100 → Fresh Student
else if level >= 400 → Graduating Student  
else → Returning Student
```
