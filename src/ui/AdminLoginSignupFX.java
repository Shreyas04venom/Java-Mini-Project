package ui;

import dao.AdminDAO;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AdminLoginSignupFX {

    public static void showAdminLoginSignup(Stage stage) {
        TabPane tabPane = new TabPane();
        Tab loginTab = new Tab("Login");
        Tab signupTab = new Tab("Sign Up");

        // --- Admin Login ---
        Label userLabel = new Label("Admin Username:");
        TextField userField = new TextField();
        Label pwLabel = new Label("Password:");
        PasswordField pwField = new PasswordField();
        Label msgLabel = new Label();
        Button loginBtn = new Button("Login");

        loginBtn.setOnAction(e -> {
            String username = userField.getText().trim();
            String pw = pwField.getText().trim();
            if (AdminDAO.loginAdmin(username, pw)) {
                AdminDashboard.showDashboard(stage);
            } else {
                msgLabel.setText("Invalid username or password.");
            }
        });

        VBox loginBox = new VBox(10, userLabel, userField, pwLabel, pwField, loginBtn, msgLabel);
        loginBox.setPadding(new Insets(20));
        loginTab.setContent(loginBox);

        // Admin Signup
        Label signupHead = new Label("Admin Sign Up");
        TextField signupUserField = new TextField();
        signupUserField.setPromptText("Set username");
        PasswordField signupPwField = new PasswordField();
        signupPwField.setPromptText("Set password");
        Label signupMsg = new Label();
        Button signupBtn = new Button("Sign Up");

        signupBtn.setOnAction(e -> {
            String username = signupUserField.getText().trim();
            String pw = signupPwField.getText().trim();
            if (AdminDAO.signupAdmin(username, pw)) {
                signupMsg.setText("Signup successful! Now login.");
            } else {
                signupMsg.setText("Signup failed: Username exists.");
            }
        });

        VBox signupBox = new VBox(15, signupHead, signupUserField, signupPwField, signupBtn, signupMsg);
        signupBox.setPadding(new Insets(30));
        signupTab.setContent(signupBox);

        tabPane.getTabs().addAll(loginTab, signupTab);

        Scene scene = new Scene(tabPane, 340, 240);
        stage.setScene(scene);
        stage.setTitle("Admin Login / Signup");
        stage.show();
    }
}
