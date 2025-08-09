package game.tresraya.Model.Utilities;

import game.tresraya.Model.Board.Board;
import game.tresraya.Model.Symbols.Symbol;

public class Tree {
    private Node root;

    public Tree(Board<Symbol> initialBoard) {
        this.root = new Node(initialBoard);
    }

    public void generatePossibleStates(Node node, Symbol currentPlayer) {
        Board<Symbol> currentBoard = node.getBoard();
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (currentBoard.getCell(i, j).isEmpty()) {
                    Board<Symbol> newBoard = cloneBoard(currentBoard);
                    newBoard.getCell(i, j).setValue(currentPlayer);
                    Node childNode = new Node(newBoard);
                    node.getChildren().add(childNode);
                }
            }
        }
    }

    public int minimax(Node node, int depth, boolean isMaximizing, Symbol aiSymbol, Symbol humanSymbol) {
        if (depth == 0 || isTerminalNode(node.getBoard())) {
            return GameUtility.calculateUtility(node.getBoard(), aiSymbol, humanSymbol);
        }

        if (isMaximizing) {
            int maxEval = Integer.MIN_VALUE;
            for (Node child : node.getChildren()) {
                int eval = minimax(child, depth - 1, false, aiSymbol, humanSymbol);
                maxEval = Math.max(maxEval, eval);
            }
            node.setUtility(maxEval);
            return maxEval;
        } else {
            int minEval = Integer.MAX_VALUE;
            for (Node child : node.getChildren()) {
                int eval = minimax(child, depth - 1, true, aiSymbol, humanSymbol);
                minEval = Math.min(minEval, eval);
            }
            node.setUtility(minEval);
            return minEval;
        }
    }


    public int[] findBestMove(Symbol aiSymbol, Symbol humanSymbol, int maxDepth) {
        generatePossibleStates(root, aiSymbol);
        minimax(root, maxDepth, true, aiSymbol, humanSymbol);

        int maxUtility = Integer.MIN_VALUE;
        int[] bestMove = new int[]{-1, -1};

        for (Node child : root.getChildren()) {
            if (child.getUtility() > maxUtility) {
                maxUtility = child.getUtility();
                bestMove = findMoveDifference(root.getBoard(), child.getBoard());
            }
        }
        return bestMove;
    }

    private Board<Symbol> cloneBoard(Board<Symbol> original) {
        Board<Symbol> clone = new Board<>();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                clone.getCell(i, j).setValue(original.getCell(i, j).getValue());
            }
        }
        return clone;
    }

    private int[] findMoveDifference(Board<Symbol> parent, Board<Symbol> child) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (parent.getCell(i, j).getValue() == null && child.getCell(i, j).getValue() != null) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }

    public static boolean isTerminalNode(Board<Symbol> board) {
        return checkWin(board) || board.isFull();
    }

    private static boolean checkWin(Board<Symbol> board) {
        return checkRows(board) || checkColumns(board) || checkDiagonals(board);
    }

    private static boolean checkRows(Board<Symbol> board) {
        for (int i = 0; i < 3; i++) {
            Symbol first = board.getCell(i, 0).getValue();
            if (first != null &&
                first.equals(board.getCell(i, 1).getValue()) &&
                first.equals(board.getCell(i, 2).getValue())) {
                return true;
            }
        }
        return false;
    }

    private static boolean checkColumns(Board<Symbol> board) {
        for (int j = 0; j < 3; j++) {
            Symbol first = board.getCell(0, j).getValue();
            if (first != null &&
                first.equals(board.getCell(1, j).getValue()) &&
                first.equals(board.getCell(2, j).getValue())) {
                return true;
            }
        }
        return false;
    }

    private static boolean checkDiagonals(Board<Symbol> board) {
        Symbol center = board.getCell(1, 1).getValue();
        if (center != null) {
            if (center.equals(board.getCell(0, 0).getValue()) &&
                center.equals(board.getCell(2, 2).getValue())) {
                return true;
            }
            if (center.equals(board.getCell(0, 2).getValue()) &&
                center.equals(board.getCell(2, 0).getValue())) {
                return true;
            }
        }
        return false;
    }
}