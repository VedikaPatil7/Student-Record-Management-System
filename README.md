# Student Record Management System

A console-based Java application to manage student records with persistent file storage.

## Objectives
- To apply Object-Oriented Programming concepts (classes, objects, encapsulation) in Java
- To perform CRUD operations (Create, Read, Update, Delete) on student data
- To practice file handling for storing data permanently
- To handle invalid user input using exception handling

## Technologies Used
- Java (JDK 17 or above)
- Java Collections (ArrayList)
- Java I/O (BufferedReader, PrintWriter)
- Git and GitHub for version control

## Features
- Add a new student (ID, name, branch, marks)
- View all students
- Search a student by ID
- Update student details
- Delete a student
- Data is saved automatically in `students.txt`

## Implementation Details
- `Student.java` is the model class with private fields, constructor, getters and setters.
- `StudentManagement.java` contains the main menu and all operations.
- Students are stored in an `ArrayList<Student>` while the program runs.
- Records are written to and read from `students.txt` so data is not lost on exit.
- Duplicate IDs are rejected, and non-numeric input is handled with try-catch.

## How to Run
1. Clone the repository: `git clone https://github.com/your-username/Student-Record-Management-System.git`
2. Compile: `javac Student.java StudentManagement.java`
3. Run: `java StudentManagement`

## Sample Output
(Add a screenshot of your program running here)

## Author
Vedika