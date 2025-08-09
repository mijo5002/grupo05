package game.tresraya.Controllers;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import game.tresraya.Model.Symbols.*;

public class AppCoordinator {
    private static AppCoordinator instance;
    private Stage primaryStage;
    private Symbol playerSymbol = new SymbolX();
    private Symbol aiSymbol = new SymbolO();

    private AppCoordinator() {}
    public Symbol getAISymbol() {
        return this.aiSymbol;
    }

    public Symbol getPlayerSymbol() {
        return this.playerSymbol;
    }
    public static AppCoordinator getInstance() {
        if (instance == null) {
            instance = new AppCoordinator();
        }
        return instance;
    }

    public void setPrimaryStage(Stage stage) {
        this.primaryStage = stage;
    }

    public void setPlayerSymbol(Symbol symbol) {
        this.playerSymbol = symbol;
        this.aiSymbol = (symbol instanceof SymbolX) ? new SymbolO() : new SymbolX();
    }

    public void loadMenuView() {
        loadFXML("/game/tresraya/views/menu_view.fxml");
    }

    public void loadGameView() {
        loadFXML("/game/tresraya/views/game_view.fxml");
    }

    public void loadSettingsView() {
        loadFXML("/game/tresraya/views/settings_view.fxml");
    }

    private void loadFXML(String path) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(path));
            Scene scene = new Scene(root);
            scene.getStylesheets().add(getClass().getResource("/game/tresraya/styles.css").toExternalForm());
            primaryStage.setScene(scene);
        } catch (IOException e) {
            System.err.println("Error loading FXML: " + path);
            e.printStackTrace();
        }
    }
}