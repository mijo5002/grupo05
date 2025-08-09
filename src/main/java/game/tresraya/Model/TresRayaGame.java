package game.tresraya.Model;

import game.tresraya.Model.Board.Board;
import game.tresraya.Model.Symbols.Symbol;
import game.tresraya.Model.Actors.Player;

public class TresRayaGame {
    private Board<Symbol> board;
    private Player currentPlayer;
    private Player humanPlayer;
    private Player aiPlayer;
    private boolean gameOver;

    public TresRayaGame(Player humanPlayer, Player aiPlayer) {
        this.board = new Board<>();
        this.humanPlayer = humanPlayer;
        this.aiPlayer = aiPlayer;
        this.currentPlayer = humanPlayer;
        this.gameOver = false;
    }

    public boolean makeMove(int row, int col) {
        if (gameOver || !board.getCell(row, col).isEmpty()) {
            return false;
        }

        board.getCell(row, col).setValue(currentPlayer.getSymbol());
        
        if (checkWinner()) {
            gameOver = true;
            return true;
        }

        if (board.isFull()) {
            gameOver = true;
            return true;
        }

        switchPlayer();
        return true;
    }

    public boolean checkWinner() {
        Symbol symbol = currentPlayer.getSymbol();
        
        for (int i = 0; i < 3; i++) {
            if (checkLine(i, 0, 0, 1, symbol) ||
                checkLine(0, i, 1, 0, symbol)) {
                return true;
            }
        }
        
        // Verificar diagonales
        return checkLine(0, 0, 1, 1, symbol) ||
            checkLine(0, 2, 1, -1, symbol);
    }

    private boolean checkLine(int startRow, int startCol, int rowStep, int colStep, Symbol symbol) {
        for (int i = 0; i < 3; i++) {
            Symbol cellSymbol = board.getCell(startRow + i * rowStep, startCol + i * colStep).getValue();
            if (cellSymbol == null || !cellSymbol.equals(symbol)) {
                return false;
            }
        }
        return true;
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == humanPlayer) ? aiPlayer : humanPlayer;
    }

    public boolean isFull() {
        return board.isFull();
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public Board<Symbol> getBoard() {
        return board;
    }
}
