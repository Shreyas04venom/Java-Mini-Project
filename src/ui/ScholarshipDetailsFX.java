package ui;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.Scholarship;
import model.Student;
import javafx.geometry.Insets;


public class ScholarshipDetailsFX {
    public static void showDetails(Stage stage, Student student, Scholarship scholarship) {

        Button backBtn = new Button("Back");
        backBtn.setOnAction(e -> StudentDashboardFX.showDashboard(stage, student));

        Label name = new Label("Name: " + scholarship.getScholarshipName());
        Label criteria = new Label("Eligibility: " + scholarship.getEligibilityCriteria());
        Label amount = new Label("Amount: ₹" + scholarship.getAmount());
        Label deadline = new Label("Deadline: " + scholarship.getDeadline());
        Button applyBtn = new Button("Apply Now");

        applyBtn.setOnAction(e -> ScholarshipFormFX.showApplyForm(stage, student, scholarship));

        VBox layout = new VBox(10, backBtn, name, criteria, amount, deadline, applyBtn);
        layout.setPadding(new Insets(20));
        Scene scene = new Scene(layout, 350, 250);
        stage.setScene(scene);
        stage.setTitle("Scholarship Details");
        stage.show();
    }
}
