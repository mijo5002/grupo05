package game.tresraya.Model.Utilities;

import java.util.ArrayList;
import java.util.List;

import game.tresraya.Model.Board.Board;
import game.tresraya.Model.Symbols.Symbol;

public class Node{
    private Board<Symbol> board;
        private int utility;
        private List<Node> children;

        public Node(Board<Symbol> board) {
            this.board = board;
            this.children = new ArrayList<>();
        }

        public Board<Symbol> getBoard() { return board; }
        public int getUtility() { return utility; }
        public void setUtility(int utility) { this.utility = utility; }
        public List<Node> getChildren() { return children; }
        public boolean isTerminalNode(){return children==null;}
}
