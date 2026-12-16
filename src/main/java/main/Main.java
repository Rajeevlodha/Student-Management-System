
package main;

import model.Student;
import service.BackupTask;
import service.StudentFileManager;
import service.StudentService;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static StudentService service = new StudentService();

    public static void addStudent() {

        int id;

        do {
            id = readInt("Enter Student ID: ");

            if (id <= 0) {
                System.out.println("ID must be positive!");
            }
            else if (service.isIdExists(id)) {
                System.out.println("Student ID already exists! Enter another ID.");
            }

        } while (id <= 0 || service.isIdExists(id));


        String name = readString("Enter Name: ");
        String course = readString("Enter Course: ");

        int age;

        do {
            age = readInt("Enter Age: ");

            if (age <= 0 || age > 100) {
                System.out.println("Age must be between 1 and 100!");
            }

        } while (age <= 0 || age > 100);

        int marks;

        do {
            marks = readInt("Enter Marks: ");

            if (marks <= 0 || marks > 100) {
                System.out.println("Marks must be between 1 and 100!");
            }

        } while (marks <= 0 || marks > 100);

        Student student = new Student(id, name, course, age, marks);

        service.addStudent(student);
    }

    // Integer Input
    public static int readInt(String message) {

        while (true) {

            System.out.print(message);
            String input = sc.nextLine().trim();

            try {
                return Integer.parseInt(input);

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }

    // String Input
    public static String readString(String message) {

        while (true) {

            System.out.print(message);
            String input = sc.nextLine().trim();

            if (input.matches("[a-zA-Z ]+")) {
                return input;
            }

            System.out.println("Only alphabets are allowed!");
        }
    }

    // Main Method
    public static void main(String[] args) {
        StudentFileManager.loadData(service.getStudents());
        boolean isOn = true;
        BackupTask backup = new BackupTask();
        backup.setDaemon(true);
        backup.start();
        while (isOn) {

            System.out.println("\n===== Student Record Manager =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Remove Student");
            System.out.println("5. Update Record");
            System.out.println("6. Exit");

            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    service.viewStudents();
                    break;

                case 3:
                    int searchId = readInt("Enter Student ID: ");
                    service.searchStudent(searchId);
                    break;

                case 4:
                    int removeId = readInt("Enter Student ID: ");
                    service.removeStudent(removeId);
                    break;

                case 5:
                    int updateId = readInt("Enter Student ID: ");
                    service.updateStudent(updateId);
                    break;

                case 6:
                    System.out.println("Thank you for using Student Record Manager!");
                    isOn = false;
                    break;

                default:
                    System.out.println("Invalid menu choice!");
            }
        }

        sc.close();
    }
}
