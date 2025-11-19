package dao;
import model.Student;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("ALL")
public class StudentDAO {
    public static void addStudent(Student student) {
        String sql = "INSERT INTO Student (name, email, phone, date_of_birth, address, academic_details) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPhone());
            ps.setString(4, student.getDateOfBirth());
            ps.setString(5, student.getAddress());
            ps.setString(6, student.getAcademicDetails());
            ps.executeUpdate();
            System.out.println("Student inserted!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM Student";
        try (Connection conn = DBConnect.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Student(
                        rs.getInt("student_id"), rs.getString("name"), rs.getString("email"),
                        rs.getString("phone"), rs.getString("date_of_birth"), rs.getString("address"), rs.getString("academic_details")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public static void updateStudentEmail(int studentId, String newEmail) {
        String sql = "UPDATE Student SET email=? WHERE student_id=?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newEmail);
            ps.setInt(2, studentId);
            ps.executeUpdate();
            System.out.println("Student email updated.");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public static void deleteStudent(int studentId) {
        String sql = "DELETE FROM Student WHERE student_id=?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.executeUpdate();
            System.out.println("Student deleted.");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // Login method
    public static Student loginStudent(String studentId, String password) {
        String sql = "SELECT * FROM Student WHERE student_id = ? AND password = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, Integer.parseInt(studentId));
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Student(rs.getInt("student_id"), rs.getString("name"), rs.getString("email"),
                        rs.getString("phone"), rs.getString("date_of_birth"), rs.getString("address"), rs.getString("academic_details"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // Signup method returning new student_id
    public static int addStudentAndGetId(Student s) {
        String sql = "INSERT INTO Student (name, email, phone, password) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getPhone());
            ps.setString(4, s.getPassword());
            int affected = ps.executeUpdate();
            if (affected > 0) {
                ResultSet keys = ps.getGeneratedKeys();
                if (keys.next()) return keys.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public static boolean updateStudentProfile(int studentId, String name, String dob, String address, String academicDetails) {
        String sql = "UPDATE Student SET name=?, date_of_birth=?, address=?, academic_details=? WHERE student_id=?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, dob);
            ps.setString(3, address);
            ps.setString(4, academicDetails);
            ps.setInt(5, studentId);
            int affected = ps.executeUpdate();
            return affected > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

}
