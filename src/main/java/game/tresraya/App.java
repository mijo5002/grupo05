package game.tresraya;

import game.tresraya.Controllers.AppCoordinator;
import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(@SuppressWarnings("exports") Stage primaryStage) {
        AppCoordinator coordinator = AppCoordinator.getInstance();
        coordinator.setPrimaryStage(primaryStage);
        coordinator.loadMenuView();
        primaryStage.setTitle("Tres en Raya");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}