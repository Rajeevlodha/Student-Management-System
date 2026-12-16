
package model;

public class Student extends Person {

    private int studentID;
    private String course;
    private float mark;

    public Student(int id, String name, String course, int age, float mark) {

        super(name, age);

        this.studentID = id;
        this.course = course;
        this.mark = mark;
    }

    @Override
    public void displayDetails() {
        System.out.println(this);
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("\n-----------------------------");
        sb.append("\n       STUDENT DETAILS");
        sb.append("\n-----------------------------");
        sb.append("\nID     : ").append(studentID);
        sb.append("\nName   : ").append(getName());
        sb.append("\nCourse : ").append(course);
        sb.append("\nAge    : ").append(getAge());
        sb.append("\nMark   : ").append(mark);
        sb.append("\n-----------------------------");

        return sb.toString();
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public float getMark() {
        return mark;
    }

    public void setMark(float mark) {
        this.mark = mark;
    }
}
