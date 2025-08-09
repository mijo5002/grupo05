package game.tresraya.Model.Utilities;

import game.tresraya.Model.Board.Board;
import game.tresraya.Model.Symbols.Symbol;

public class GameUtility {
    public static int calculateUtility(Board<Symbol> board, Symbol player, Symbol opponent) {
        int playerLines = countPotentialLines(board, player);
        int opponentLines = countPotentialLines(board, opponent);
        return playerLines - opponentLines;
    }

    private static int countPotentialLines(Board<Symbol> board, Symbol symbol) {
        int count = 0;
        
        for (int i = 0; i < 3; i++) {
            if (isLineAvailable(board, i, 0, 0, 1, symbol)) count++;
            if (isLineAvailable(board, 0, i, 1, 0, symbol)) count++;
        }
        
        if (isLineAvailable(board, 0, 0, 1, 1, symbol)) count++;
        if (isLineAvailable(board, 0, 2, 1, -1, symbol)) count++;
        
        return count;
    }

    private static boolean isLineAvailable(Board<Symbol> board, int startRow, int startCol, int rowStep, int colStep, Symbol symbol) {
        for (int i = 0; i < 3; i++) {
            Symbol cellSymbol = board.getCell(startRow + i * rowStep, startCol + i * colStep).getValue();
            if (cellSymbol != null && !cellSymbol.equals(symbol)) {
                return false;
            }
        }
        return true;
    }
}