import java.sql.*;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // Add Student
    public static void addStudent() {

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = Integer.parseInt(sc.nextLine());

            if (age <= 0) {
                System.out.println("Age must be greater than zero.");
                return;
            }

            Student student = new Student(name, email, course, age);

            String sql = "INSERT INTO students(name,email,course,age) VALUES(?,?,?,?)";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, student.getName());
                ps.setString(2, student.getEmail());
                ps.setString(3, student.getCourse());
                ps.setInt(4, student.getAge());

                ps.executeUpdate();

                System.out.println("Student Added Successfully!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // View All Students
    public static void viewStudents() {

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            String sql = "SELECT * FROM students";

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                System.out.println("\n===== STUDENT RECORDS =====");

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    Student student = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("course"),
                        rs.getInt("age")
                    );

                    displayStudent(student);
                }

                if (!found) {
                    System.out.println("No Students Found!");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Search Student
    public static void searchStudent() {

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());

            String sql = "SELECT * FROM students WHERE id=?";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        Student student = new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("course"),
                            rs.getInt("age")
                        );

                        displayStudent(student);

                    } else {
                        System.out.println("Student Not Found!");
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Update Student
    public static void updateStudent() {

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());

            String sql = "UPDATE students SET name=?, email=?, course=?, age=? WHERE id=?";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                System.out.print("Enter New Name: ");
                ps.setString(1, sc.nextLine());

                System.out.print("Enter New Email: ");
                ps.setString(2, sc.nextLine());

                System.out.print("Enter New Course: ");
                ps.setString(3, sc.nextLine());

                System.out.print("Enter New Age: ");
                int age = Integer.parseInt(sc.nextLine());

                if (age <= 0) {
                    System.out.println("Age must be greater than zero.");
                    return;
                }

                ps.setInt(4, age);
                ps.setInt(5, id);

                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Student Updated Successfully!");
                } else {
                    System.out.println("Student Not Found!");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Delete Student
    public static void deleteStudent() {

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());

            String sql = "DELETE FROM students WHERE id=?";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);

                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Student Deleted Successfully!");
                } else {
                    System.out.println("Student Not Found!");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Display Student Details
    public static void displayStudent(Student student) {

        System.out.println("----------------------------");
        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("Email: " + student.getEmail());
        System.out.println("Course: " + student.getCourse());
        System.out.println("Age: " + student.getAge());
        System.out.println("----------------------------");
    }

    // Main Menu
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n================================");
            System.out.println("    STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("\nEnter Your Choice: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    addStudent();
                    break;

                case "2":
                    viewStudents();
                    break;

                case "3":
                    searchStudent();
                    break;

                case "4":
                    updateStudent();
                    break;

                case "5":
                    deleteStudent();
                    break;

                case "6":
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}