import java.util.Scanner;

class Student {
    int id;
    String name;
    String department;
    double cgpa;
}

public class SimpleStudentManagement {

    static Student[] students = new Student[100];
    static int count = 0;
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            if (choice == 1) {
                addStudent();
            } else if (choice == 2) {
                viewStudents();
            } else if (choice == 3) {
                searchStudent();
            } else if (choice == 4) {
                updateStudent();
            } else if (choice == 5) {
                deleteStudent();
            } else if (choice != 0) {
                System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        System.out.println("Program ended.");
    }

    static void addStudent() {

        Student s = new Student();

        System.out.print("Enter ID: ");
        s.id = input.nextInt();
        input.nextLine();

        System.out.print("Enter Name: ");
        s.name = input.nextLine();

        System.out.print("Enter Department: ");
        s.department = input.nextLine();

        System.out.print("Enter CGPA: ");
        s.cgpa = input.nextDouble();

        students[count] = s;
        count++;

        System.out.println("Student added.");
    }

    static void viewStudents() {

        if (count == 0) {
            System.out.println("No students available.");
            return;
        }

        for (int i = 0; i < count; i++) {
            printStudent(students[i]);
        }
    }

    static void searchStudent() {

        System.out.print("Enter ID to search: ");
        int id = input.nextInt();

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (students[i].id == id) {
                printStudent(students[i]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    static void updateStudent() {

        System.out.print("Enter ID to update: ");
        int id = input.nextInt();
        input.nextLine();

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (students[i].id == id) {

                System.out.print("Enter new Name: ");
                students[i].name = input.nextLine();

                System.out.print("Enter new Department: ");
                students[i].department = input.nextLine();

                System.out.print("Enter new CGPA: ");
                students[i].cgpa = input.nextDouble();

                System.out.println("Student updated.");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    static void deleteStudent() {

        System.out.print("Enter ID to delete: ");
        int id = input.nextInt();

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (students[i].id == id) {

                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }

                students[count - 1] = null;
                count--;

                System.out.println("Student deleted.");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    static void printStudent(Student s) {

        System.out.println(
            "ID: " + s.id +
            ", Name: " + s.name +
            ", Dept: " + s.department +
            ", CGPA: " + s.cgpa
        );
    }
}