package game.tresraya.Controllers;

import javafx.fxml.FXML;

public class MenuController {
    private final AppCoordinator coordinator = AppCoordinator.getInstance();

    @FXML
    private void handleStartGame() {
        coordinator.loadGameView();
    }

    @FXML
    private void handleOpenSettings() {
        coordinator.loadSettingsView();
    }

    @FXML
    private void handleExit() {
        System.exit(0);
    }
}