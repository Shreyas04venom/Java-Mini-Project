package model;

public class Student {
    private int studentId;
    private String name, email, phone, dateOfBirth, address, academicDetails;
    private String password; // <-- NEW FIELD

    // Constructor with password (used for signup/login)
    public Student(int studentId, String name, String email, String phone, String dateOfBirth,
                   String address, String academicDetails) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        this.academicDetails = academicDetails;
    }

    // Getter and Setter for password
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    // Other getters/setters...
    // For example:
    public int getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getDateOfBirth() { return dateOfBirth; }
    public String getAddress() { return address; }
    public String getAcademicDetails() { return academicDetails; }
}
