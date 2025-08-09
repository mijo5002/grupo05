package game.tresraya.Controllers;

import game.tresraya.Model.Symbols.SymbolX;
import game.tresraya.Model.Symbols.SymbolO;
import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import game.tresraya.Model.Symbols.*;
public class SettingsController {
    @FXML private ToggleGroup symbolGroup;
    @FXML private RadioButton radioX;
    @FXML private RadioButton radioO;
    
    private final AppCoordinator coordinator = AppCoordinator.getInstance();

    @FXML
    private void initialize() {
        radioX.setSelected(coordinator.getPlayerSymbol() instanceof SymbolX);
    }

    @FXML
    private void handleSave() {
        Symbol selectedSymbol = (symbolGroup.getSelectedToggle() == radioX)
            ? new SymbolX() : new SymbolO();
        coordinator.setPlayerSymbol(selectedSymbol);
        coordinator.loadMenuView();
    }

    @FXML
    private void handleCancel() {
        coordinator.loadMenuView();
    }
}