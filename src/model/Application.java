package model;

public class Application {
    private int applicationId;
    private String scholarshipName;
    private String submissionDate, status, remarks, scholarshipType;
    private int studentId, adminId, scholarshipId;

    private String incomeCertificate;
    private String casteCertificate;
    private String marksheet;
    private String identityProof;
    private String admissionLetter;
    private String photo;

    public Application(int applicationId, String submissionDate, String status, String remarks, String scholarshipType, int studentId, int adminId, int scholarshipId, String scholarshipName, String incomeCertificate, String casteCertificate, String marksheet, String admissionLetter, String photo, String identityProof) {
        this.applicationId = applicationId;
        this.submissionDate = submissionDate;
        this.status = status;
        this.remarks = remarks;
        this.scholarshipType = scholarshipType;
        this.studentId = studentId;
        this.adminId = adminId;
        this.scholarshipId = scholarshipId;
        this.scholarshipName = scholarshipName;
        this.incomeCertificate = incomeCertificate;
        this.casteCertificate = casteCertificate;
        this.marksheet = marksheet;
        this.identityProof = identityProof;
        this.admissionLetter = admissionLetter;
        this.photo = photo;
    }
    public int getApplicationId() { return applicationId; }
    public String getSubmissionDate() { return submissionDate; }
    public String getStatus() { return status; }
    public void setStatus(String val) { status = val; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String val) { remarks = val; }
    public String getScholarshipType() { return scholarshipType; }
    public int getStudentId() { return studentId; }
    public int getAdminId() { return adminId; }
    public int getScholarshipId() { return scholarshipId; }
    public String getScholarshipName() { return scholarshipName; }
    public void setScholarshipName(String val) { scholarshipName = val; }


    // Document Getters
    public String getIncomeCertificate() { return incomeCertificate; }
    public void setIncomeCertificate(String val) { incomeCertificate = val; }

    public String getCasteCertificate() { return casteCertificate; }
    public void setCasteCertificate(String val) { casteCertificate = val; }

    public String getMarksheet() { return marksheet; }
    public void setMarksheet(String val) { marksheet = val; }

    public String getIdentityProof() { return identityProof; }
    public void setIdentityProof(String val) { identityProof = val; }

    public String getAdmissionLetter() { return admissionLetter; }
    public void setAdmissionLetter(String val) { admissionLetter = val; }

    public String getPhoto() { return photo; }
    public void setPhoto(String val) { photo = val; }

}
