# Course Registration System

A beginner-friendly console-based Java project that demonstrates the Java Collection Framework.

## Features
- View available courses
- Register a student for a course
- View a student's registered courses
- Search for a course by ID
- Cancel a registration
- Update available seats after registration or cancellation

## Java Collections Used
- `ArrayList<Course>` stores course objects.
- `HashMap<Integer, ArrayList<Integer>>` maps each student ID to their registered course IDs.

## Requirements
- Java JDK 8 or later

## How to Run

Open a terminal in this project folder and run:

```bash
javac CourseRegistrationSystem.java
java CourseRegistrationSystem
```

## Note
This is a console-based demonstration. Data is stored in memory and is reset when the program exits. It does not use a database or graphical website interface.
