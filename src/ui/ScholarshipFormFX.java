package ui;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.*;
import model.Student;
import model.Scholarship;
import dao.ApplicationDAO;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class ScholarshipFormFX {

    public static void showApplyForm(Stage stage, Student student, Scholarship scholarship) {

        Label schLabel = new Label("Apply for: " + scholarship.getScholarshipName());
        Label eligibilityLabel = new Label("Eligibility: " + scholarship.getEligibilityCriteria());

        TextField incomeField = new TextField();
        incomeField.setPromptText("Annual Family Income (₹)");

        TextField marksField = new TextField();
        marksField.setPromptText("Previous Year Marks (%)");

        ComboBox<String> categoryBox = new ComboBox<>(
                FXCollections.observableArrayList("SC", "ST", "OBC", "SEBC", "EWS", "General", "Other")
        );
        categoryBox.setPromptText("Category");

        File[] incomeCert = new File[1];
        File[] casteCert = new File[1];
        File[] marksheet = new File[1];
        File[] idProof = new File[1];
        File[] admissionLetter = new File[1];
        File[] photo = new File[1];

        Label incCertLabel = new Label("No file chosen");
        Label casteCertLabel = new Label("No file chosen");
        Label marksheetLabel = new Label("No file chosen");
        Label idProofLabel = new Label("No file chosen");
        Label admLetterLabel = new Label("No file chosen");
        Label photoLabel = new Label("No file chosen");

        // Red * for required
        Label incReqStar = new Label("*");
        incReqStar.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
        Label marksheetReqStar = new Label("*");
        marksheetReqStar.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
        Label idProofReqStar = new Label("*");
        idProofReqStar.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
        Label admReqStar = new Label("*");
        admReqStar.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
        Label photoReqStar = new Label("*");
        photoReqStar.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");

        // File chooser buttons
        Button upIncomeCertBtn = new Button("Upload Income Certificate (PDF)");
        upIncomeCertBtn.setOnAction(e -> {
            File f = pickFile(stage, "PDF Files (*.pdf)", "*.pdf");
            if (f != null) { incomeCert[0] = f; incCertLabel.setText(f.getName()); }
        });
        Button upCasteCertBtn = new Button("Upload Caste/Disability Certificate (PDF)");
        upCasteCertBtn.setOnAction(e -> {
            File f = pickFile(stage, "PDF Files (*.pdf)", "*.pdf");
            if (f != null) { casteCert[0] = f; casteCertLabel.setText(f.getName()); }
        });
        Button upMarksheetBtn = new Button("Upload Marksheet (PDF)");
        upMarksheetBtn.setOnAction(e -> {
            File f = pickFile(stage, "PDF Files (*.pdf)", "*.pdf");
            if (f != null) { marksheet[0] = f; marksheetLabel.setText(f.getName()); }
        });
        Button upIdProofBtn = new Button("Upload Identity Proof (PDF)");
        upIdProofBtn.setOnAction(e -> {
            File f = pickFile(stage, "PDF Files (*.pdf)", "*.pdf");
            if (f != null) { idProof[0] = f; idProofLabel.setText(f.getName()); }
        });
        Button upAdmissionLetterBtn = new Button("Upload Admission Letter (PDF)");
        upAdmissionLetterBtn.setOnAction(e -> {
            File f = pickFile(stage, "PDF Files (*.pdf)", "*.pdf");
            if (f != null) { admissionLetter[0] = f; admLetterLabel.setText(f.getName()); }
        });
        Button upPhotoBtn = new Button("Upload Recent Photo (JPG/PNG)");
        upPhotoBtn.setOnAction(e -> {
            File f = pickFile(stage, "Image Files (*.jpg, *.png)", "*.jpg", "*.png");
            if (f != null) { photo[0] = f; photoLabel.setText(f.getName()); }
        });

        Button submitBtn = new Button("Submit Application");
        Label msgLabel = new Label();

        Button backBtn = new Button("Back");
        backBtn.setOnAction(e -> StudentDashboardFX.showDashboard(stage, student));

        submitBtn.setOnAction(e -> {
            if (incomeField.getText().isEmpty() || marksField.getText().isEmpty() || categoryBox.getValue() == null ||
                    incomeCert[0] == null || marksheet[0] == null || idProof[0] == null || admissionLetter[0] == null || photo[0] == null) {
                msgLabel.setText("Please fill all fields and upload all required documents!");
                return;
            }
            String destFolder = "uploaded_docs";
            boolean success = ApplicationDAO.addApplication(
                    student.getStudentId(),
                    scholarship.getScholarshipId(),
                    incomeField.getText(),
                    marksField.getText(),
                    categoryBox.getValue(),
                    saveAndGetPath(incomeCert[0], destFolder),
                    saveAndGetPath(casteCert[0], destFolder),
                    saveAndGetPath(marksheet[0], destFolder),
                    saveAndGetPath(idProof[0], destFolder),
                    saveAndGetPath(admissionLetter[0], destFolder),
                    saveAndGetPath(photo[0], destFolder)
            );
            if (success) msgLabel.setText("Application submitted! Status: Under Scrutiny.");
            else msgLabel.setText("Submission failed. Please try again.");
        });

        VBox docFields = new VBox(7, backBtn,
                new HBox(10, upIncomeCertBtn, incReqStar, incCertLabel),
                new HBox(10, upCasteCertBtn, casteCertLabel),
                new HBox(10, upMarksheetBtn, marksheetReqStar, marksheetLabel),
                new HBox(10, upIdProofBtn, idProofReqStar, idProofLabel),
                new HBox(10, upAdmissionLetterBtn, admReqStar, admLetterLabel),
                new HBox(10, upPhotoBtn, photoReqStar, photoLabel)
        );

        VBox form = new VBox(12,
                schLabel, eligibilityLabel,
                new HBox(10, new Label("Annual Income:"), incomeField),
                new HBox(10, new Label("Marks (%):"), marksField),
                new HBox(10, new Label("Category:"), categoryBox),
                new Label("Upload Documents:"),
                docFields,
                submitBtn,
                msgLabel
        );
        form.setPadding(new Insets(20));

        Scene scene = new Scene(form, 520, 530);
        stage.setScene(scene);
        stage.setTitle("Apply for " + scholarship.getScholarshipName());
        stage.show();
    }

    // FileChooser utility
    private static File pickFile(Stage stage, String name, String... extFilters) {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Select File");
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter(name, extFilters));
        return chooser.showOpenDialog(stage);
    }

    private static String saveAndGetPath(File f, String destDir) {
        if (f == null) return null;
        try {
            File dir = new File(destDir);
            if (!dir.exists()) dir.mkdirs();
            File dest = new File(dir, f.getName());
            if (!f.getAbsolutePath().equals(dest.getAbsolutePath())) {
                Files.copy(
                        f.toPath(), dest.toPath(),
                        StandardCopyOption.REPLACE_EXISTING
                );
            }
            return dest.getAbsolutePath();
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }
}
