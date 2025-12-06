module edu.westga.capstone2025.team4.brackets {
    requires javafx.controls;
    requires javafx.fxml;

    opens edu.westga.capstone2025.team4.brackets to javafx.fxml;
    exports edu.westga.capstone2025.team4.brackets;
}