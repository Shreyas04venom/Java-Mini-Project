package model;

public class Scholarship {
    private int scholarshipId;
    private String scholarshipName, eligibilityCriteria;
    private double amount;
    private String deadline;

    public Scholarship(int scholarshipId, String scholarshipName, String eligibilityCriteria, double amount, String deadline) {
        this.scholarshipId = scholarshipId;
        this.scholarshipName = scholarshipName;
        this.eligibilityCriteria = eligibilityCriteria;
        this.amount = amount;
        this.deadline = deadline;
    }
    public int getScholarshipId() { return scholarshipId; }
    public String getScholarshipName() { return scholarshipName; }
    public String getEligibilityCriteria() { return eligibilityCriteria; }
    public double getAmount() { return amount; }
    public String getDeadline() { return deadline; }
}
