package game.tresraya.Controllers;

import game.tresraya.Model.TresRayaGame;
import game.tresraya.Model.Symbols.Symbol;
import game.tresraya.Model.Actors.ConcretePlayer;
import game.tresraya.Model.Actors.Machine;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

public class GameController {
    @FXML private GridPane gridBoard;
    @FXML private Label lblStatus;
    
    private TresRayaGame game;
    private final AppCoordinator coordinator = AppCoordinator.getInstance();

    @FXML
    private void initialize() {
        initializeGame();
    }

    private void initializeGame() {
        this.game = new TresRayaGame(
            new ConcretePlayer("Humano", coordinator.getPlayerSymbol()),
            new Machine(coordinator.getAISymbol())
        );
        initializeBoard();
    }

    private void initializeBoard() {
        gridBoard.getChildren().clear();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                final int row = i, col = j;
                Button btn = new Button();
                btn.setPrefSize(100, 100);
                btn.setOnAction(e -> handleMove(row, col));
                gridBoard.add(btn, col, row);
            }
        }
    }

    private void handleMove(int row, int col) {
        if (game.makeMove(row, col)) {
            updateBoard();
        }
    }

    private void updateBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                Button btn = (Button) gridBoard.getChildren().get(i * 3 + j);
                Symbol symbol = game.getBoard().getCell(i, j).getValue();
                btn.setText(symbol != null ? String.valueOf(symbol.symbol) : "");
                btn.setDisable(symbol != null);
            }
        }
        updateStatus();
    }

    private void updateStatus() {
        String status = game.checkWinner()
            ? "Ganador: " + (game.getCurrentPlayer() instanceof ConcretePlayer ? "Jugador" : "IA")
            : game.isFull() ? "¡Empate!" : "Turno: " + (game.getCurrentPlayer() instanceof ConcretePlayer ? "Jugador" : "IA");
        lblStatus.setText(status);
    }

    @FXML
    private void handleRestart() {
        initializeGame();
    }

    @FXML
    private void handleReturnToMenu() {
        coordinator.loadMenuView();
    }
}
