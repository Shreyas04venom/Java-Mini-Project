package model;

public class Admin {
    private int adminId;
    private String username;
    private String password;
    private String name;
    private String email;
    private String role;

    // Profile-only constructor
    public Admin(int adminId, String name, String email, String role) {
        this.adminId = adminId;
        this.name = name;
        this.email = email;
        this.role = role;
    }

    // Full constructor (credentials + profile)
    public Admin(int adminId, String name, String email, String role, String username, String password) {
        this.adminId = adminId;
        this.name = name;
        this.email = email;
        this.role = role;
        this.username = username;
        this.password = password;
    }

    public int getAdminId() { return adminId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
}
