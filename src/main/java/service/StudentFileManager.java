
package service;

import model.Student;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class StudentFileManager {

    public static void saveData(HashMap<Integer, Student> students) {

        try {
            FileWriter fw = new FileWriter("students.txt");

            for (Student s : students.values()) {

                fw.write(
                        s.getStudentID() + "," +
                                s.getName() + "," +
                                s.getCourse() + "," +
                                s.getAge() + "," +
                                s.getMark() + "\n"
                );
            }

            fw.close();

        } catch (IOException e) {

            System.out.println("File error!");
        }
    }
    public static void loadData(HashMap<Integer, Student> students) {

        try {
            File file = new File("students.txt");
            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {

                String line = reader.nextLine();
                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String course = data[2];
                int age = Integer.parseInt(data[3]);
                float marks = Float.parseFloat(data[4]);

                Student student = new Student(id, name, course, age, marks);

                students.put(id, student);
            }

            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println("No previous data found!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid student data found in file!");
        }
        }
    }

