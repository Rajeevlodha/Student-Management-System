package service;

import main.Main;
import model.Student;
import java.util.HashMap;
import java.util.Scanner;

public class StudentService implements RecordOperations {

    private HashMap<Integer, Student> students = new HashMap<>();
    Scanner sc = new Scanner(System.in);

    public static int readInt(Scanner sc, String message) {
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
    public static String readString(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();

            if (input.matches("[a-zA-Z ]+")) {
                return input;
            }

            System.out.println("Only alphabets are allowed!");
        }
    }

    @Override
    public void addStudent(Student student) {
            int id = student.getStudentID();

            if (students.containsKey(id)) {
                System.out.println("Student ID already exists!");
                return;
            }

        students.put(id, student);

        StudentFileManager.saveData(students);

        System.out.println("Student added successfully!");

    }

    @Override
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No student data is available");
            return;
        }

        for (Student student : students.values()) {
            student.displayDetails();
        }
    }

    @Override
    public void searchStudent(int id) {

        if (students.containsKey(id)) {

            Student student = students.get(id);

            student.displayDetails();

        } else {

            System.out.println("Student is not available!");
        }
    }

    @Override
    public void updateStudent(int id) {

        if (students.containsKey(id)) {

            Student student = students.get(id);

            System.out.println("1. Update Name");
            System.out.println("2. Update Age");
            System.out.println("3. Update Course");
            System.out.println("4. Update Marks");
            System.out.println("5. Update All");

            int choice = main.Main.readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    student.setName(main.Main.readString("Enter New Name: "));
                    break;

                case 2:
                    int age = Main.readInt("Enter New Age: ");

                    if (age > 0 && age <= 100) {
                        student.setAge(age);
                    } else {
                        System.out.println("Invalid Age!");
                        return;
                    }
                    break;

                case 3:
                    student.setCourse(Main.readString("Enter New Course: "));
                    break;

                case 4:
                    int marks = Main.readInt("Enter New Marks: ");

                    if (marks >= 0 && marks <= 100) {
                        student.setMark(marks);
                    } else {
                        System.out.println("Marks must be between 0 and 100!");
                        return;
                    }
                    break;

                case 5:
                    student.setName(Main.readString("Enter New Name: "));
                    student.setAge(Main.readInt("Enter New Age: "));
                    student.setCourse(Main.readString("Enter New Course: "));
                    student.setMark(Main.readInt("Enter New Marks: "));
                    break;

                default:
                    System.out.println("Invalid Choice!");
                    return;
            }

            System.out.println("Student data updated successfully!");
            StudentFileManager.saveData(students);

        } else {

            System.out.println("Student does not exist!");
        }
    }

    @Override
    public void removeStudent(int id) {

        if (students.containsKey(id)) {

            students.remove(id);

            StudentFileManager.saveData(students);

            System.out.println("Student removed successfully!");

        } else {

            System.out.println("Student does not exist!");
        }
    }

public HashMap<Integer, Student> getStudents() {
    return students;
    }
    public boolean isIdExists(int id) {
        return students.containsKey(id);
    }

}