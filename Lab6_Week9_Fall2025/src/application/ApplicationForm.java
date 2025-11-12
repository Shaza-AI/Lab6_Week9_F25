package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ApplicationForm extends Application {

    @Override
    public void start(Stage primaryStage) {

        // --- TextFields ---
        TextField txtFirst = new TextField(); txtFirst.setPromptText("First Name");
        TextField txtLast = new TextField(); txtLast.setPromptText("Last Name");
        TextField txtEmail = new TextField(); txtEmail.setPromptText("Email");
        TextField txtPortfolio = new TextField(); txtPortfolio.setPromptText("Portfolio");
        TextField txtPosition = new TextField(); txtPosition.setPromptText("Position");
        TextField txtSalary = new TextField(); txtSalary.setPromptText("Salary");
        TextField txtStart = new TextField(); txtStart.setPromptText("Start Date");
        TextField txtPhone = new TextField(); txtPhone.setPromptText("Phone");
        TextField txtFax = new TextField(); txtFax.setPromptText("Fax");
        TextField txtRelocate = new TextField(); txtRelocate.setPromptText("Relocate");
        TextField txtLastCompany = new TextField(); txtLastCompany.setPromptText("Last Company");
        TextField txtComments = new TextField(); txtComments.setPromptText("Comments");

        // --- Buttons ---
        Button btnSubmit = new Button("Submit");
        Button btnRead = new Button("Read Data");

        // --- TextArea for reading data ---
        TextArea txtArea = new TextArea();
        txtArea.setPrefHeight(200);

        // --- Submit Button Action ---
        btnSubmit.setOnAction(e -> {
            try (Connection conn = DBConnection.connect()) {
                String sql = "INSERT INTO application_form (firstname, lastname, email, portfolio, position, salary, startDate, phone, fax, relocate, lastCompany, comments) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, txtFirst.getText());
                ps.setString(2, txtLast.getText());
                ps.setString(3, txtEmail.getText());
                ps.setString(4, txtPortfolio.getText());
                ps.setString(5, txtPosition.getText());
                ps.setString(6, txtSalary.getText());
                ps.setString(7, txtStart.getText());
                ps.setString(8, txtPhone.getText());
                ps.setString(9, txtFax.getText());
                ps.setString(10, txtRelocate.getText());
                ps.setString(11, txtLastCompany.getText());
                ps.setString(12, txtComments.getText());
                ps.executeUpdate();
                txtArea.setText("✅ Record inserted successfully!");
            } catch (Exception ex) {
                txtArea.setText("❌ Error: " + ex.getMessage());
            }
        });

        // --- Read Button Action ---
        btnRead.setOnAction(e -> {
            txtArea.clear();
            try (Connection conn = DBConnection.connect()) {
                String sql = "SELECT * FROM application_form";
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    txtArea.appendText(
                            rs.getInt("id") + " - " +
                            rs.getString("firstname") + " " +
                            rs.getString("lastname") + " | " +
                            rs.getString("email") + " | " +
                            rs.getString("position") + "\n"
                    );
                }
            } catch (Exception ex) {
                txtArea.setText("❌ Error: " + ex.getMessage());
            }
        });

        // --- Layout ---
        VBox root = new VBox(8,
                txtFirst, txtLast, txtEmail, txtPortfolio, txtPosition,
                txtSalary, txtStart, txtPhone, txtFax, txtRelocate,
                txtLastCompany, txtComments, btnSubmit, btnRead, txtArea
        );
        root.setPadding(new Insets(15));

        // --- Scene and Stage ---
        Scene scene = new Scene(root, 400, 650);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Job Application Form");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
