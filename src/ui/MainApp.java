package ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        VBox studentCard = new VBox();
        studentCard.setStyle("-fx-border-color: #008cff; -fx-border-width: 2; -fx-background-color: #ecf4ff; -fx-padding: 25; -fx-spacing: 20; -fx-alignment: center; -fx-background-radius: 10; -fx-border-radius: 10;");
        studentCard.setPrefSize(170, 140);
        Label stuLabel = new Label("Student");
        stuLabel.setStyle("-fx-font-size: 20; -fx-font-weight: bold; -fx-text-fill: #005fa3;");
        studentCard.getChildren().add(stuLabel);
        studentCard.setOnMouseClicked(e -> StudentLoginSignupFX.showLoginSignupScreen(primaryStage));

        VBox adminCard = new VBox();
        adminCard.setStyle("-fx-border-color: #f47b00; -fx-border-width: 2; -fx-background-color: #fff4e4; -fx-padding: 25; -fx-spacing: 20; -fx-alignment: center; -fx-background-radius: 10; -fx-border-radius: 10;");
        adminCard.setPrefSize(170, 140);
        Label admLabel = new Label("Admin");
        admLabel.setStyle("-fx-font-size: 20; -fx-font-weight: bold; -fx-text-fill: #bb5400;");
        adminCard.getChildren().add(admLabel);
        adminCard.setOnMouseClicked(e -> AdminLoginSignupFX.showAdminLoginSignup(primaryStage));

        HBox cardRow = new HBox(40, studentCard, adminCard);
        cardRow.setPadding(new Insets(50));
        cardRow.setStyle("-fx-alignment: center;");

        Scene scene = new Scene(cardRow, 440, 240, Color.WHITE);
        primaryStage.setTitle("Scholarship Management Home");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
