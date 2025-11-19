package dao;

import model.Application;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("ALL")
public class ApplicationDAO {
    // Add application using Application object (matches full Application fields)
    public static void addApplication(Application a) {
        String sql = "INSERT INTO Application (submission_date, status, remarks, scholarship_type, student_id, admin_id, scholarship_id, " +
                "income_certificate, caste_certificate, marksheet, identity_proof, admission_letter, photo) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getSubmissionDate());
            ps.setString(2, a.getStatus());
            ps.setString(3, a.getRemarks());
            ps.setString(4, a.getScholarshipType());
            ps.setInt(5, a.getStudentId());
            ps.setInt(6, a.getAdminId());
            ps.setInt(7, a.getScholarshipId());
            ps.setString(8, a.getIncomeCertificate());
            ps.setString(9, a.getCasteCertificate());
            ps.setString(10, a.getMarksheet());
            ps.setString(11, a.getIdentityProof());
            ps.setString(12, a.getAdmissionLetter());
            ps.setString(13, a.getPhoto());
            ps.executeUpdate();
            System.out.println("Application submitted.");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // Get all applications, map all document fields and scholarship name from join
    public static List<Application> getAllApplications() {
        List<Application> list = new ArrayList<>();
        String sql = "SELECT a.*, s.scholarship_name FROM Application a JOIN Scholarship s ON a.scholarship_id = s.scholarship_id";
        try (Connection conn = DBConnect.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Application(
                        rs.getInt("application_id"),
                        rs.getString("submission_date"),
                        rs.getString("status"),
                        rs.getString("remarks"),
                        rs.getString("scholarship_type"),
                        rs.getInt("student_id"),
                        rs.getInt("admin_id"),
                        rs.getInt("scholarship_id"),
                        rs.getString("scholarship_name"),
                        rs.getString("income_certificate"),
                        rs.getString("caste_certificate"),
                        rs.getString("marksheet"),
                        rs.getString("identity_proof"),
                        rs.getString("admission_letter"),
                        rs.getString("photo")
                ));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    // Get applications for a specific student
    public static List<Application> getApplicationsForStudent(int studentId) {
        List<Application> list = new ArrayList<>();
        String sql = "SELECT a.*, s.scholarship_name FROM Application a JOIN Scholarship s ON a.scholarship_id = s.scholarship_id WHERE a.student_id = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Application(
                        rs.getInt("application_id"),
                        rs.getString("submission_date"),
                        rs.getString("status"),
                        rs.getString("remarks"),
                        rs.getString("scholarship_type"),
                        rs.getInt("student_id"),
                        rs.getInt("admin_id"),
                        rs.getInt("scholarship_id"),
                        rs.getString("scholarship_name"),
                        rs.getString("income_certificate"),
                        rs.getString("caste_certificate"),
                        rs.getString("marksheet"),
                        rs.getString("identity_proof"),
                        rs.getString("admission_letter"),
                        rs.getString("photo")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }

    // Status and remarks updater
    public static boolean updateApplicationStatus(int appId, String newStatus, String newRemarks) {
        String sql = "UPDATE Application SET status=?, remarks=? WHERE application_id=?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newStatus);
            ps.setString(2, newRemarks);
            ps.setInt(3, appId);
            int affected = ps.executeUpdate();
            return affected > 0;
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    public static boolean addApplication(
            int studentId,
            int scholarshipId,
            String annualIncome,
            String previousMarks,
            String category,
            String incomeCertPath,
            String casteCertPath,
            String marksheetPath,
            String idProofPath,
            String admissionLetterPath,
            String photoPath
    ) {
        String sql = "INSERT INTO Application (" +
                "student_id, scholarship_id, annual_income, previous_marks, category, " +
                "income_certificate, caste_certificate, marksheet, identity_proof, " +
                "admission_letter, photo, status" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.setInt(2, scholarshipId);
            ps.setString(3, annualIncome);
            ps.setString(4, previousMarks);
            ps.setString(5, category);
            ps.setString(6, incomeCertPath);
            ps.setString(7, casteCertPath);
            ps.setString(8, marksheetPath);
            ps.setString(9, idProofPath);
            ps.setString(10, admissionLetterPath);
            ps.setString(11, photoPath);
            ps.setString(12, "Under Scrutiny"); // Initial status

            int affected = ps.executeUpdate();
            return affected > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

}
