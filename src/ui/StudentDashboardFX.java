package ui;

import dao.ApplicationDAO;
import dao.ScholarshipDAO;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Application;
import model.Scholarship;
import model.Student;

import java.util.List;

public class StudentDashboardFX {
    public static void showDashboard(Stage stage, Student student) {
        List<Scholarship> scholarships = ScholarshipDAO.getAllScholarships();

        ListView<Scholarship> listView = new ListView<>();
        listView.getItems().addAll(scholarships);
        listView.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Scholarship item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getScholarshipName());
            }
        });

        VBox root = getVBox(stage, student, listView);
        Scene scene = new Scene(root, 420, 350);
        stage.setScene(scene);
        stage.setTitle("Available Scholarships");
        stage.show();
    }

    private static VBox getVBox(Stage stage, Student student, ListView<Scholarship> listView) {

        Button editProfileBtn = new Button("Edit Profile");
        editProfileBtn.setOnAction(e -> EditProfileFX.showEditProfile(stage, student));

        Button viewDetailsBtn = new Button("View Details");
        Label infoLabel = new Label();

        Button myAppsBtn = new Button("My Applications");
        myAppsBtn.setOnAction(e -> {
            List<Application> apps = ApplicationDAO.getApplicationsForStudent(student.getStudentId());
            TableView<Application> appTable = new TableView<>();
            TableColumn<Application, String> schCol = new TableColumn<>("Scholarship");
            TableColumn<Application, String> statusCol = new TableColumn<>("Status");
            TableColumn<Application, String> remarksCol = new TableColumn<>("Remarks");

            schCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getScholarshipName()));
            statusCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getStatus()));
            remarksCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getRemarks()));

            appTable.getColumns().addAll(schCol, statusCol, remarksCol);
            ObservableList<Application> appObsList = FXCollections.observableArrayList(apps);
            appTable.setItems(appObsList);

            Button backBtn = new Button("Back");
            backBtn.setOnAction(ev -> StudentDashboardFX.showDashboard(stage, student));

            VBox appView = new VBox(18, new Label("My Applications"), appTable, backBtn);
            appView.setPadding(new Insets(16));
            Scene scene = new Scene(appView, 500, 350);
            stage.setScene(scene);
            stage.setTitle("Application Progress");
            stage.show();
        });

        viewDetailsBtn.setOnAction(e -> {
            Scholarship selected = listView.getSelectionModel().getSelectedItem();
            if (selected != null)
                ScholarshipDetailsFX.showDetails(stage, student, selected);
            else
                infoLabel.setText("Select a scholarship first.");
        });
        Button logoutBtn = new Button("Log Out");
        logoutBtn.setOnAction(e -> StudentLoginSignupFX.showLoginSignupScreen(stage));

        VBox root = new VBox(15, logoutBtn, editProfileBtn, myAppsBtn, listView, viewDetailsBtn, infoLabel);
        root.setPadding(new Insets(20, 20, 20, 20));
        return root;
    }
}
