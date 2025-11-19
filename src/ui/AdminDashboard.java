package ui;

import dao.ApplicationDAO;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Application;

import java.util.List;

public class AdminDashboard {
    public static void showDashboard(Stage stage) {
        Label titleLabel = new Label("Received Applications");

        List<Application> appList = ApplicationDAO.getAllApplications();
        TableView<Application> appTable = new TableView<>();
        appTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Application, String> studentCol = new TableColumn<>("Student ID");
        TableColumn<Application, String> schCol = new TableColumn<>("Scholarship");
        TableColumn<Application, String> statusCol = new TableColumn<>("Status");
        TableColumn<Application, String> remarksCol = new TableColumn<>("Remarks");

        studentCol.setCellValueFactory(data -> new SimpleStringProperty(String.valueOf(data.getValue().getStudentId())));
        schCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getScholarshipName()));
        statusCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getStatus()));
        remarksCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getRemarks()));

        appTable.getColumns().addAll(
                studentCol,
                schCol,
                statusCol,
                remarksCol
        );

        ObservableList<Application> appObsList = FXCollections.observableArrayList(appList);
        appTable.setItems(appObsList);

        // Status update UI
        Label actLabel = new Label("Update Status & Remarks");
        ComboBox<String> statusCombo = new ComboBox<>();
        statusCombo.getItems().addAll("Under Scrutiny", "Approved", "Rejected", "Fund Disbursed");
        TextField remarksField = new TextField();
        Button updateBtn = new Button("Update");
        Label updLabel = new Label();

        updateBtn.setOnAction(e -> {
            Application selected = appTable.getSelectionModel().getSelectedItem();
            if (selected != null) {
                String newStatus = statusCombo.getValue();
                String newRemarks = remarksField.getText();
                boolean success = ApplicationDAO.updateApplicationStatus(selected.getApplicationId(), newStatus, newRemarks);
                if (success) {
                    updLabel.setText("Status updated!");
                    selected.setStatus(newStatus);
                    selected.setRemarks(newRemarks);
                    appTable.refresh();
                } else {
                    updLabel.setText("Update failed!");
                }
            } else {
                updLabel.setText("Select an application first!");
            }
        });

        Button logoutBtn = new Button("Log Out");
        logoutBtn.setOnAction(e -> AdminLoginSignupFX.showAdminLoginSignup(stage));

        VBox layout = new VBox(16, logoutBtn, titleLabel, appTable, actLabel, statusCombo, remarksField, updateBtn, updLabel);
        layout.setPadding(new Insets(20));
        stage.setScene(new Scene(layout, 700, 500));
        stage.setTitle("Admin Dashboard");
        stage.show();
    }
}
