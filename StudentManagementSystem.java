import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {
    private static ArrayList<Student> studentList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;

        System.out.println("Welcome to Student Record Management System");
        while (!exit) {
            showMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: updateStudent(); break;
                case 4: deleteStudent(); break;
                case 5:
                    System.out.println("Exiting... Thank you!");
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice! Please enter a valid option.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\nMenu Options:");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Exit");
    }

    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        int id = getIntInput("Enter Student ID: ");
        if (findStudentById(id) != null) {
            System.out.println("Student with this ID already exists. Use Update option.");
            return;
        }
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        double marks = getDoubleInput("Enter Student Marks: ");

        Student student = new Student(id, name, marks);
        studentList.add(student);
        System.out.println("Student added successfully!");
    }

    private static void viewStudents() {
        System.out.println("\n--- Student Records ---");
        if (studentList.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        int id = getIntInput("Enter Student ID to update: ");
        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Student with ID " + id + " not found.");
            return;
        }

        System.out.print("Enter new name (leave blank to keep '" + student.getName() + "'): ");
        String name = scanner.nextLine();
        if (!name.trim().isEmpty()) {
            student.setName(name);
        }

        System.out.print("Enter new marks (or -1 to keep " + student.getMarks() + "): ");
        double marks = getDoubleInputAllowingSkip();
        if (marks >= 0) {
            student.setMarks(marks);
        }

        System.out.println("Student updated successfully!");
    }

    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        int id = getIntInput("Enter Student ID to delete: ");
        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Student with ID " + id + " not found.");
            return;
        }

        studentList.remove(student);
        System.out.println("Student deleted successfully!");
    }

    private static Student findStudentById(int id) {
        for (Student s : studentList) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    // Helper method to safely read int input
    private static int getIntInput(String prompt) {
        int value = -1;
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                value = Integer.parseInt(input);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter an integer.");
            }
        }
        return value;
    }

    // Helper method to safely read double input
    private static double getDoubleInput(String prompt) {
        double value = -1;
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                value = Double.parseDouble(input);
                if (value < 0) {
                    System.out.println("Please enter a non-negative value.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
        return value;
    }

    // Special helper to allow -1 as skip indicator for marks in update
    private static double getDoubleInputAllowingSkip() {
        while (true) {
            String input = scanner.nextLine();
            try {
                double value = Double.parseDouble(input);
                if (value >= 0 || value == -1) {
                    return value;
                } else {
                    System.out.print("Invalid input. Enter non-negative number or -1 to skip: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a number or -1 to skip: ");
            }
        }
    }
}
