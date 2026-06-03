package sriram;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    public void addStudent(Student s) {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO student(name,rollno,department,marks) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, s.getName());
            ps.setString(2, s.getRollno());
            ps.setString(3, s.getDepartment());
            ps.setInt(4, s.getMarks());

            ps.executeUpdate();

            System.out.println("Student Added Successfully");

        } catch(Exception e) {
            System.out.println(e);
        }
    }

public void deleteStudent(int id) {

    try {

        Connection con = DBConnection.getConnection();

        String query = "DELETE FROM student WHERE id=?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if(rows > 0) {
            System.out.println("Student deleted successfully");
        } else {
            System.out.println("Student not found");
        }

    } catch(Exception e) {
        System.out.println(e);
    }
}
public void viewStudents() {

    try {

        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM student";

        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        while(rs.next()) {

            System.out.println(
                rs.getInt("id") + " | " +
                rs.getString("name") + " | " +
                rs.getString("rollno") + " | " +
                rs.getString("department") + " | " +
                rs.getInt("marks")
            );
        }

    } catch(Exception e) {
        System.out.println(e);
    }
}
public void updateMarks(String rollno, int marks) {

    try {

        Connection con = DBConnection.getConnection();

        String query =
                "UPDATE student SET marks=? WHERE rollno=?";

        PreparedStatement ps =
                con.prepareStatement(query);

        ps.setInt(1, marks);
        ps.setString(2, rollno);

        int rows = ps.executeUpdate();

        if(rows > 0) {
            System.out.println("Marks Updated Successfully");
        } else {
            System.out.println("Student Not Found");
        }

    } catch(Exception e) {
        System.out.println(e);
    }
}
public void searchStudent(String rollno) {

    try {

        Connection con = DBConnection.getConnection();

        String query = "SELECT * FROM student WHERE rollno=?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, rollno);

        ResultSet rs = ps.executeQuery();

        if(rs.next()) {

            System.out.println(
                rs.getInt("id") + " | " +
                rs.getString("name") + " | " +
                rs.getString("rollno") + " | " +
                rs.getString("department") + " | " +
                rs.getInt("marks")
            );

        } else {
            System.out.println("Student not found");
        }

    } catch(Exception e) {
        System.out.println(e);
    }
}
public void deleteStudent(String rollno) {

    try {

        Connection con = DBConnection.getConnection();

        String query =
                "DELETE FROM student WHERE rollno=?";

        PreparedStatement ps =
                con.prepareStatement(query);

        ps.setString(1, rollno);

        int rows = ps.executeUpdate();

        if(rows > 0) {
            System.out.println("Student Deleted Successfully");
        } else {
            System.out.println("Student Not Found");
        }

    } catch(Exception e) {
        System.out.println(e);
    }
}
}