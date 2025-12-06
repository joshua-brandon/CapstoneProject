package edu.westga.capstone2025.team4.brackets;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class HomePageController {

    @FXML
    private Button logInButton;

    @FXML
    private void initialize() {
        logInButton.setOnAction(event -> {
			try {
				handleSignInButton();
			} catch (IOException e) {
				e.printStackTrace();
			}
		});
    }

    private void handleSignInButton() throws IOException {
    	App.setRoot("loginForm");
    }
}
