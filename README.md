# Assignment 1: Object-Oriented Student Management System

## A. Project Overview

This project is a console-based Object-Oriented Student Management System written in Java. Its main goal is to manage student academic records—including student details, GPAs, and earned credits—and organize students into courses.

The project integrates core Java and OOP concepts:

* **Classes and Objects:** Modeling real-world entities (`Student` and `Course`).
* **Encapsulation and Data Hiding:** Protecting class fields with the `private` access modifier and exposing controlled access via getters, setters, and validation methods.
* **Composition:** Embedding an array of `Student` objects inside the `Course` class.
* **Arrays, Loops, and Conditional Logic:** Processing student collections to compute course averages, identify honors students, and find top performers.

---

## B. Class Descriptions

### 1. `Student` Class

Represents an individual student and manages their academic standing.

* **Private Fields:** `name` (`String`), `id` (`String`), `major` (`String`), `gpa` (`double`), and `credits` (`int`).
* **Constructor:** `Student(String name, String id, String major)` initializes personal details and sets default `gpa` to `0.0` and `credits` to `0`.
* **Methods:**
* Standard getters and setters for all fields with validation.
* `addCredits(int c)`: Safely increments earned credits when `c > 0`.
* `updateGPA(double newGPA)`: Updates the student's GPA within the valid range (`0.0` to `4.0`).
* `isHonors()`: Returns `true` if `gpa >= 3.5`, and `false` otherwise.
* `toString()`: Returns a formatted string summary of the student's attributes.



### 2. `Course` Class

Represents an academic course and demonstrates **composition** by containing an array of `Student` objects (`Student[] students`).

* **Private Fields:** `courseName` (`String`), `instructor` (`String`), and `students` (`Student[]`).
* **Constructor:** `Course(String courseName, String instructor, int size)` initializes course details and allocates the student array of the given size.
* **Methods:**
* `addStudent(Student s, int index)`: Inserts a `Student` object at the specified index with bounds and null checks.
* `courseAverageGPA()`: Iterates through enrolled students and calculates their average GPA.
* `highestCreditStudent()`: Finds and returns the `Student` object with the highest number of earned credits.
* `toString()`: Returns an overview of the course, enrollment count, and average GPA.



---

## C. Instructions to Compile and Run

1. Open a terminal and navigate to the `src` directory:

```bash
cd src

```

2. Compile all Java source files:

```bash
javac *.java

```

3. Run the main driver program:

```bash
java Main

```

---

## D. Screenshots
The screenshot below demonstrates the console output of the program, displaying student records, course summary statistics, and array processing results:

![Program Output](docs/screenshots/output.png)

---

## E. Reflection
Through this assignment, I practiced translating object-oriented design principles into a working Java application. Implementing the `Student` and `Course` classes helped me understand how objects interact through composition and how static utility methods can process arrays of custom objects cleanly.

One of the main challenges was handling edge cases, such as preventing out-of-bounds array insertions and avoiding `NullPointerException` when iterating over partially filled object arrays. Applying encapsulation proved especially beneficial because keeping fields `private` and validating updates inside methods ensured that invalid GPA values or negative credits could not corrupt the program's state.
