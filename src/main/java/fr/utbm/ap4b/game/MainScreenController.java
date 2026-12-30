package fr.utbm.ap4b.game;

import javafx.application.Platform;
import javafx.fxml.FXML;

public class MainScreenController {

    @FXML
    private void quitApp() {
        Platform.exit();
    }
}