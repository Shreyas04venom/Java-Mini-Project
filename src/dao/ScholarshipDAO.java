package dao;
import model.Scholarship;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("ALL")
public class ScholarshipDAO {
    public static void addScholarship(Scholarship s) {
        String sql = "INSERT INTO Scholarship (scholarship_name, eligibility_criteria, amount, deadline) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getScholarshipName());
            ps.setString(2, s.getEligibilityCriteria());
            ps.setDouble(3, s.getAmount());
            ps.setString(4, s.getDeadline());
            ps.executeUpdate();
            System.out.println("Scholarship added.");
        } catch (SQLException e) { e.printStackTrace(); }
    }
    public static List<Scholarship> getAllScholarships() {
        List<Scholarship> list = new ArrayList<>();
        String sql = "SELECT * FROM Scholarship";
        try (Connection conn = DBConnect.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Scholarship(
                        rs.getInt("scholarship_id"), rs.getString("scholarship_name"),
                        rs.getString("eligibility_criteria"), rs.getDouble("amount"), rs.getString("deadline")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
    // Similarly add update and delete methods
}
