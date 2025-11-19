package ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import dao.StudentDAO;
import model.Student;

public class StudentLoginSignupFX extends Application {

    private Stage stage;

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;

        // Tabs for Login and Signup
        TabPane tabPane = new TabPane();
        Tab loginTab = new Tab("Login");
        Tab signupTab = new Tab("Signup");

        // --- Login Form ---
        TextField loginIdField = new TextField();
        loginIdField.setPromptText("Student ID");
        PasswordField loginPwField = new PasswordField();
        loginPwField.setPromptText("Password");
        Button loginBtn = new Button("Login");
        Label loginMsg = new Label();

        loginBtn.setOnAction(e -> {
            String id = loginIdField.getText().trim();
            String pw = loginPwField.getText().trim();
            Student student = StudentDAO.loginStudent(id, pw);
            if (student != null) {
                loginMsg.setText("Login successful!");
                StudentDashboardFX.showDashboard(stage, student);
            } else {
                loginMsg.setText("Invalid ID or password.");
            }
        });

        VBox loginBox = new VBox(10, new Label("Login"), loginIdField, loginPwField, loginBtn, loginMsg);
        loginBox.setPadding(new Insets(20));
        loginTab.setContent(loginBox);

        // --- Signup Form ---
        TextField nameField = new TextField();
        nameField.setPromptText("Name");
        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        TextField phoneField = new TextField();
        phoneField.setPromptText("Mobile");
        PasswordField pwField = new PasswordField();
        pwField.setPromptText("Create Password");
        Button signupBtn = new Button("Signup");
        Label signupMsg = new Label();

        signupBtn.setOnAction(e -> {
            Student s = new Student(0, nameField.getText(), emailField.getText(), phoneField.getText(), "", "", "");
            s.setPassword(pwField.getText());
            int newId = StudentDAO.addStudentAndGetId(s);  // Returns auto student_id
            if (newId > 0) {
                signupMsg.setText("Signup successful! Your Student ID: " + newId);
                // Here you could add code to send email/SMS if desired
            } else {
                signupMsg.setText("Signup failed. Try again.");
            }
        });

        VBox signupBox = new VBox(10, new Label("Signup"), nameField, emailField, phoneField, pwField, signupBtn, signupMsg);
        signupBox.setPadding(new Insets(20));
        signupTab.setContent(signupBox);

        tabPane.getTabs().addAll(loginTab, signupTab);

        Scene scene = new Scene(tabPane, 350, 320);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Student Login / Signup");
        primaryStage.show();
    }

    public static void showLoginSignupScreen(Stage stage) {
        StudentLoginSignupFX app = new StudentLoginSignupFX();
        app.start(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
