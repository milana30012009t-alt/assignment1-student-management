# Assignment 1, OOP Java
## A. Project Overview

The program stores information about students. It allows changing their data,
finds the best results and shows how the program reacts to invalid data.

Classes: Student, Course, Main

What was used:
- classes and objects (Student, Course, created with new)
- constructors (Student sets GPA = 0 and credits = 0)
- fields and methods (addCredits, updateGPA, isHonors)
- encapsulation (private fields + getters/setters with validation)
- arrays of objects (Student[] array in Main and Course)
- loops and conditions (for loop over the array, if for checks)
- composition (Course contains students)
- static methods (getTopStudent, countHonors, totalCredits)
## B. Class Descriptions

### Student
This class describes one student.

Fields: name, id, major (String), gpa (double), credits (int). All of them are private.

Constructor: takes name, id and major. GPA and credits start from 0.

Methods:
- getters and setters: let you read and change the fields. Setters check the data first, for example GPA can't be less than 0 or more than 4
- addCredits: adds credits to the student. If the number is 0 or negative, it shows an error
- updateGPA: sets a new GPA if it is between 0 and 4
- isHonors: returns true if GPA is 3.5 or higher
- toString: prints all info about the student

### Course
This class describes a course with students in it.

Fields: courseName, instructor (String) and students (Student[] array).

Constructor: takes the course name, instructor and size, and creates an empty array for students.

Methods:
- addStudent: puts a student into the array by index. If the index is wrong, it shows an error
- courseAverageGPA: counts the average GPA of all students in the course (skips empty places)
- highestCreditStudent: finds the student with the most credits
- toString: shows the course name, instructor, size and average GPA

Composition: Course contains Student objects inside its array, so a course is made of students.
## C. How to Compile and Run

```cd src```
```javac *.java```
```java Main```

## D. Screenshots

![Program output](docs/screenshots/output.png)
## E. Reflection

In this assignment I learned how to write programs that store student data and change it.
Now I understand what classes, objects and constructors are. I also learned how to use
loops, arrays and conditions, and how to find the maximum and count the average in an
array of objects.

The hardest part for me was to understand how classes work and how to use them in
practice. It was also hard to understand why we need `this` and to choose the right
parameters for methods. I learned that private fields are protected: they can't be
changed or read directly from outside like public fields. Because of this, all changes
go through setters, and the setters check the data, so for example GPA can't be set
to 7 or -5.