package spyte.xyz.radiopico_gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class RadioPicoController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        System.out.println("Test");
        //welcomeText.setText("Welcome to JavaFX Application!");
    }
}
