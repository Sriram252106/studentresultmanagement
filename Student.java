package sriram;

public class Student {

    private int id;
    private String name;
    private String rollno;
    private String department;
    private int marks;

    public Student(String name, String rollno, String department, int marks) {
        this.name = name;
        this.rollno = rollno;
        this.department = department;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public String getRollno() {
        return rollno;
    }

    public String getDepartment() {
        return department;
    }

    public int getMarks() {
        return marks;
    }
}