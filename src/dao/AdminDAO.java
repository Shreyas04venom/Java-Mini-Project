package dao;

import model.Admin;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminDAO {
    // Signup using username, password
    public static boolean signupAdmin(String username, String password) {
        String checkSql = "SELECT COUNT(*) FROM Admin WHERE username=?";
        String createSql = "INSERT INTO Admin(username, password) VALUES (?, ?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement checkPs = conn.prepareStatement(checkSql)) {
            checkPs.setString(1, username);
            ResultSet rs = checkPs.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) return false; // Username exists
            try (PreparedStatement createPs = conn.prepareStatement(createSql)) {
                createPs.setString(1, username);
                createPs.setString(2, password);
                createPs.executeUpdate();
                return true;
            }
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    // Login using username, password
    public static boolean loginAdmin(String username, String password) {
        String sql = "SELECT * FROM Admin WHERE username=? AND password=?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) { e.printStackTrace(); }
        return false;
    }

    // Add admin profile details (same as your old addAdmin)
    public static void addAdmin(Admin admin) {
        String sql = "INSERT INTO Admin (name, email, role, username, password) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, admin.getName());
            ps.setString(2, admin.getEmail());
            ps.setString(3, admin.getRole());
            ps.setString(4, admin.getUsername());
            ps.setString(5, admin.getPassword());
            ps.executeUpdate();
            System.out.println("Admin added.");
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public static List<Admin> getAllAdmins() {
        List<Admin> list = new ArrayList<>();
        String sql = "SELECT * FROM Admin";
        try (Connection conn = DBConnect.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Admin(rs.getInt("admin_id"), rs.getString("name"), rs.getString("email"), rs.getString("role"), rs.getString("username"), rs.getString("password")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

}
