# Code Explanation

## Grade Management System

### 1. Introduction

The Grade Management System is a Java console-based application developed to manage student marks and analyse academic performance.

It uses Java concepts such as classes, objects, arrays, ArrayList, loops, conditional statements, methods and exception handling.

### 2. GradeManagementSystem.java

This is the main class of the project.

Responsibilities:

- Displays the main menu.
- Accepts user input.
- Adds student names and marks.
- Displays student records.
- Calculates student averages.
- Finds top performers.
- Generates performance reports.
- Searches for students.
- Displays grade distribution.
- Validates user input.

It uses a switch statement to execute the selected menu option.

### 3. StudentGrade.java

This class represents an individual student.

It contains:

- Student name.
- Array of subject marks.

Methods:

- `getStudentName()` returns the student name.
- `getMarks()` returns the subject marks.
- `calculateAverage()` calculates average marks.
- `getHighestMark()` finds the highest subject mark.
- `getLowestMark()` finds the lowest subject mark.

### 4. GradeCalculator.java

This class calculates the grade based on the student's average marks.

Grade categories:

| Average | Grade |
|---|---|
| 90–100 | A |
| 80–89 | B |
| 70–79 | C |
| 60–69 | D |
| Below 60 | F |

It uses if-else statements to assign grades.

### 5. GradeManager.java

This class manages student records.

It uses an ArrayList to store student objects.

Methods:

- `addStudent()` adds a student record.
- `getAllStudents()` returns all student records.
- `getStudentCount()` returns the total number of students.

### 6. Java Concepts Used

- Arrays: Store marks for five subjects.
- ArrayList: Store multiple student records.
- For loops: Process student marks and records.
- While loops: Display the menu and validate marks.
- Switch statements: Handle menu selections.
- If-else statements: Assign grades and compare marks.
- Methods: Divide the application into reusable operations.
- Exception handling: Handle invalid input.

### 7. Conclusion

The project demonstrates the practical use of Java programming concepts to create a simple student grade management application.
