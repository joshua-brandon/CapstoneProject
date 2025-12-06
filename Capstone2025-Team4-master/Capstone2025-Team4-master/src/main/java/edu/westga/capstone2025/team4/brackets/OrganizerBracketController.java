package edu.westga.capstone2025.team4.brackets;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Alert.AlertType;

public class OrganizerBracketController {
	
	@FXML
    private Button homeButton;

    @FXML
    private Button aboutButton;

    @FXML
    private Button eventsButton;

    @FXML
    private Button teamsViewerViewButton;
    
    @FXML
    private Button teamsTeamMemberViewButton;
    
    @FXML
    private Button teamsOrganizerViewButton;

    @FXML
    private Button historyButton;

    @FXML
    private Button accountButton;
    
    @FXML
    private Button clearAllButton;

    @FXML
    private Button importTeamsButton;

    @FXML
    private Button exportTeamsButton;

    @FXML
    private void initialize() {
    	// Add event handlers or any initialization code here
    	homeButton.setOnAction(event -> {
			try {
				handleHomeButton();
			} catch (IOException e) {
				e.printStackTrace();
			}
		});
        aboutButton.setOnAction(event -> {
			try {
				handleAboutButton();
			} catch (IOException e) {
				e.printStackTrace();
			}
		});
        eventsButton.setOnAction(event -> {
			try {
				handleEventsButton();
			} catch (IOException e) {
				e.printStackTrace();
			}
		});
        historyButton.setOnAction(event -> {
			try {
				handleHistoryButton();
			} catch (IOException e) {
				e.printStackTrace();
			}
		});
        teamsViewerViewButton.setOnAction(event -> {
			try {
				handleTeamsViewerViewButton();
			} catch (IOException e) {
				e.printStackTrace();
			}
		});
        teamsTeamMemberViewButton.setOnAction(event -> {
			try {
				handleTeamsTeamMemberViewButton();
			} catch (IOException e) {
				e.printStackTrace();
			}
		});
        teamsOrganizerViewButton.setOnAction(event -> {
			try {
				handleTeamsOrganizerViewButton();
			} catch (IOException e) {
				e.printStackTrace();
			}
		});
        accountButton.setOnAction(event -> handleAccountButton());
        clearAllButton.setOnAction(event -> handleClearAllButton());
        importTeamsButton.setOnAction(event -> handleImportTeamsButton());
        exportTeamsButton.setOnAction(event -> handleExportTeamsButton());
    }

    private void handleHomeButton() throws IOException {
        App.setRoot("homePageLoggedIn");
    }

    private void handleAboutButton() throws IOException {
    	App.setRoot("aboutPage");
    }

    private void handleEventsButton() throws IOException {
        App.setRoot("eventPage");
    }

    private void handleHistoryButton() throws IOException {
        App.setRoot("historyPage");
    }

    private void handleTeamsViewerViewButton() throws IOException {
    	App.setRoot("teamsViewerView");
    }
    
    private void handleTeamsTeamMemberViewButton() throws IOException {
    	App.setRoot("teamsMemberView");
    }
    
    private void handleTeamsOrganizerViewButton() throws IOException {
    	App.setRoot("teamsOrganizerView");
    }

    private void handleAccountButton() {
    	Alert alert = new Alert(AlertType.INFORMATION);
        alert.setContentText("Hello there");
        alert.showAndWait();
    }

    private void handleClearAllButton() {
    	Alert alert = new Alert(AlertType.INFORMATION);
        alert.setContentText("Teams have been cleared");
        alert.showAndWait();
    }

    private void handleImportTeamsButton() {
    	Alert alert = new Alert(AlertType.INFORMATION);
        alert.setContentText("Teams have been imported");
        alert.showAndWait();
    }

    private void handleExportTeamsButton() {
    	Alert alert = new Alert(AlertType.INFORMATION);
        alert.setContentText("Teams have been exported");
        alert.showAndWait();
    }
}
