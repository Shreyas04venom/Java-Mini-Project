package ui;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.Student;
import dao.StudentDAO;
import javafx.geometry.Insets;

public class EditProfileFX {
    public static void showEditProfile(Stage stage, Student student) {

        Button backBtn = new Button("Back");
        backBtn.setOnAction(e -> StudentDashboardFX.showDashboard(stage, student));

        TextField nameField = new TextField(student.getName());
        DatePicker dobPicker = new DatePicker(); // Set to student's DOB if available
        String dobStr = student.getDateOfBirth(); // e.g. "2002-05-31"
        if (dobStr != null && !dobStr.isEmpty()) {
            dobPicker.setValue(java.time.LocalDate.parse(dobStr));
        }
        TextArea addressArea = new TextArea(student.getAddress());
        TextField academicField = new TextField(student.getAcademicDetails());

        Button saveBtn = new Button("Save Changes");
        Label msgLabel = new Label();

        saveBtn.setOnAction(e -> {
            String name = nameField.getText();
            String dob = dobPicker.getValue() != null ? dobPicker.getValue().toString() : "";
            String address = addressArea.getText();
            String academic = academicField.getText();

            boolean ok = StudentDAO.updateStudentProfile(
                    student.getStudentId(), name, dob, address, academic
            );
            if (ok) msgLabel.setText("Profile updated!");
            else msgLabel.setText("Error saving profile.");
        });

        VBox layout = new VBox(12, backBtn,
                new Label("Name:"), nameField,
                new Label("Date of Birth:"), dobPicker,
                new Label("Address:"), addressArea,
                new Label("Academic Details:"), academicField,
                saveBtn, msgLabel
        );
        layout.setPadding(new Insets(18,18,18,18));
        Scene scene = new Scene(layout, 320, 400);
        stage.setScene(scene);
        stage.setTitle("Edit Profile");
        stage.show();
    }
}
