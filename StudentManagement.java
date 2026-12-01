import java.io.*;
import java.util.*;

public class StudentManagement {
    private static final String FILE_NAME = "students.txt";
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadFromFile();
        int choice;
        do {
            System.out.println("\n===== Student Record Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = readInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: searchStudent(); break;
                case 4: updateStudent(); break;
                case 5: deleteStudent(); break;
                case 6:
                    saveToFile();
                    System.out.println("Data saved. Goodbye!");
                    break;
                default: System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private static Student findById(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }

    private static void addStudent() {
        System.out.print("Enter ID: ");
        int id = readInt();
        if (findById(id) != null) {
            System.out.println("A student with this ID already exists.");
            return;
        }
        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter Branch: ");
        String branch = sc.nextLine().trim();
        System.out.print("Enter Marks: ");
        double marks = readDouble();

        students.add(new Student(id, name, branch, marks));
        saveToFile();
        System.out.println("Student added successfully.");
    }

    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        System.out.println("\n--- Student Records ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private static void searchStudent() {
        System.out.print("Enter ID to search: ");
        Student s = findById(readInt());
        if (s == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println(s);
        }
    }

    private static void updateStudent() {
        System.out.print("Enter ID to update: ");
        Student s = findById(readInt());
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.print("Enter new Name: ");
        s.setName(sc.nextLine().trim());
        System.out.print("Enter new Branch: ");
        s.setBranch(sc.nextLine().trim());
        System.out.print("Enter new Marks: ");
        s.setMarks(readDouble());
        saveToFile();
        System.out.println("Student updated successfully.");
    }

    private static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        Student s = findById(readInt());
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        students.remove(s);
        saveToFile();
        System.out.println("Student deleted successfully.");
    }

    private static void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                pw.println(s.getId() + "," + s.getName() + "," + s.getBranch() + "," + s.getMarks());
            }
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    private static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                if (p.length == 4) {
                    students.add(new Student(Integer.parseInt(p[0]), p[1], p[2], Double.parseDouble(p[3])));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}