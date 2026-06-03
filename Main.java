package sriram;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        while(true) {

            System.out.println("\n===== Student Result Management =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. search student");
            System.out.println("4. Update Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch(choice) {

            case 1:

                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Roll No: ");
                String rollno = sc.nextLine();

                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                System.out.print("Enter Marks: ");
                int marks = sc.nextInt();

                Student s = new Student(
                        name,
                        rollno,
                        department,
                        marks
                );

                dao.addStudent(s);

                break;

            case 2:

                dao.viewStudents();

                break;
                
            case 3:

                sc.nextLine();

                System.out.print("Enter Roll Number: ");

                String Rollno = sc.nextLine();

                dao.searchStudent(Rollno);

                break;  
                
            case 4:

                sc.nextLine();

                System.out.print("Enter Roll Number: ");
                String updateRoll = sc.nextLine();

                System.out.print("Enter New Marks: ");
                int newMarks = sc.nextInt();

                dao.updateMarks(updateRoll, newMarks);

                break;
                
            case 5:

                sc.nextLine();

                System.out.print("Enter Roll Number: ");

                String deleteRoll = sc.nextLine();

                dao.deleteStudent(deleteRoll);

                break;

            case 6:

                System.out.println("Program Ended");
                sc.close();
                System.exit(0);

            default:

                System.out.println("Invalid Choice");
            }
        }
    }
}