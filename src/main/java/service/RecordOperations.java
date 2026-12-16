package service;
import model.Student;
public interface RecordOperations {

    void addStudent(Student student);

    void viewStudents();

    void searchStudent(int id);

    void updateStudent(int id);

    void removeStudent(int id);
}


/*
 public static void addStudent(Scanner sc) {
        int id;
        do {
            id = readInt(sc, "Enter Student ID: ");

            if (id <= 0) {
                System.out.println("ID must be positive!");
            }
        } while (id <= 0);
        if (students.containsKey(id)) {
            System.out.println("Student ID already exists!");
            return;
        }
        String name = readString(sc, "Enter Name: ");
        String course = readString(sc, "Enter Course: ");
        int age;
        do {
            age = readInt(sc, "Enter Age: ");

            if (age <= 0 || age > 100) {
                System.out.println("Age must be between 1 and 100!");
            }

        } while (age <= 0 || age > 100);
        int marks;
        do {
            marks = readInt(sc, "Enter Marks: ");

            if (marks <= 0 || marks > 100) {
                System.out.println("marks must be between 1 and 100!");
            }

        } while (marks <= 0 || marks > 100);

        Student s = new Student(id, name, course, age, marks);
        students.put(id, s);
        System.out.println("model.Student added successfully!");
    }

    static void viewStudent() {
        if (students.isEmpty()) {
            System.out.println("No student data is available");
        } else {
            for (Student s : students.values()) {
                System.out.println(s);
            }
        }
    }

    public static void searchStudent(Scanner sc){
        int id = readInt(sc,"Enter students ID: ");
        if (students.containsKey(id)){
            System.out.println(students.get(id));
        }else {
            System.out.println("model.Student is not Available");
        }
    }

    public static void removeStudent(Scanner sc){
        int id = readInt(sc, "Enter model.Student ID: ");
        if (students.containsKey(id)) {
            students.remove(id);
            System.out.println("model.Student removed successfully!");
        } else {
            System.out.println("model.Student does not exist!");
        }
    }

    public static void updateStudent(Scanner sc){

            int id = readInt(sc, "Enter model.Student ID: ");

            if (students.containsKey(id)) {

                Student student = students.get(id);

                System.out.println("1. Update Name");
                System.out.println("2. Update Age");
                System.out.println("3. Update Course");
                System.out.println("4. Update Marks");
                System.out.println("5. Update All");

                int choice = readInt(sc, "Enter your choice: ");

                switch (choice) {

                    case 1:
                        student.setName(readString(sc,"Enter New Name: "));
                        break;

                    case 2:
                        student.setAge(readInt(sc, "Enter New Age: "));
                        break;

                    case 3:
                        student.setCourse(readString(sc,"Enter New Course: "));
                        break;
                    case 4:
                        student.setMark(readInt(sc,"Enter New Marks: "));
                        break;
                    case 5:
                        student.setName(readString(sc,"Enter New Name: "));

                        student.setAge(readInt(sc, "Enter New Age: "));

                        student.setCourse(readString(sc,"Enter New Course: "));

                        student.setMark(readInt(sc,"Enter New Marks: "));
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                        return;
                }

                System.out.println("model.Student data updated successfully!");

            } else {
                System.out.println("model.Student does not exist!");
            }
    }

    // for getting integer input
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

    // for getting String input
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

 */