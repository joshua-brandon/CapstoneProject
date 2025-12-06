package edu.westga.capstone2025.team4.brackets;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginFormController {

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button signInButton;

    @FXML
    private Button forgotPasswordButton;

    @FXML
    private void initialize() {
        // Add event handlers or any initialization code here
        signInButton.setOnAction(event -> {
			try {
				handleSignInButton();
			} catch (IOException e) {
				e.printStackTrace();
			}
		});
        forgotPasswordButton.setOnAction(event -> handleForgotPasswordButton());
    }

    private void handleSignInButton() throws IOException {
        String email = emailField.getText();
        String password = passwordField.getText();
        System.out.println("Signed in with email: " + email + " and password: " + password);
        App.setRoot("homePageLoggedIn");
    }

    private void handleForgotPasswordButton() {
        System.out.println("Forgot password button clicked");
    }
}
