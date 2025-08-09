package game.tresraya.Model.Actors;
import game.tresraya.Model.Symbols.Symbol;

public class ConcretePlayer extends Player{
    public ConcretePlayer(String ID, Symbol symbol){
        this.ID = ID;
        this.symbol = symbol;
    }
    public void setID(String iD) {
        ID = iD;
    }
    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }
}
