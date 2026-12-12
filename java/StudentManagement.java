import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {

    // One student record
    static class Student {
        int id;
        String name;
        int marks;

        Student(int id, String name, int marks) {
            this.id = id;
            this.name = name;
            this.marks = marks;
        }
    }

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1.Add  2.View  3.Search  4.Delete  5.Exit");
            int choice = readNumber("Choice: ");

            if (choice == 1) addStudent();
            else if (choice == 2) viewStudents();
            else if (choice == 3) searchStudent();
            else if (choice == 4) deleteStudent();
            else if (choice == 5) break;
            else System.out.println("Invalid choice");
        }
    }

    // Keeps asking until the user types a whole number
    static int readNumber(String message) {
        while (true) {
            System.out.print(message);
            if (!sc.hasNextLine()) System.exit(0);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number");
            }
        }
    }

    // Returns the student with this id, or null if not found
    static Student findById(int id) {
        for (Student s : students) {
            if (s.id == id) return s;
        }
        return null;
    }

    static void addStudent() {
        int id = readNumber("ID: ");
        if (findById(id) != null) {
            System.out.println("ID already exists");
            return;
        }
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty");
            return;
        }
        int marks = readNumber("Marks (0-100): ");
        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100");
            return;
        }
        students.add(new Student(id, name, marks));
        System.out.println("Student added");
    }

    static void viewStudents() {
        if (students.isEmpty()) System.out.println("No students yet");
        for (Student s : students) print(s);
    }

    static void searchStudent() {
        Student s = findById(readNumber("ID to search: "));
        if (s == null) System.out.println("Not found");
        else print(s);
    }

    static void deleteStudent() {
        Student s = findById(readNumber("ID to delete: "));
        if (s == null) {
            System.out.println("Not found");
        } else {
            students.remove(s);
            System.out.println("Deleted");
        }
    }

    static void print(Student s) {
        System.out.println(s.id + " | " + s.name + " | " + s.marks);
    }
}
