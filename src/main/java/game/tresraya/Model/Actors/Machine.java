package game.tresraya.Model.Actors;

import game.tresraya.Model.Symbols.Symbol;

public class Machine extends Player{
    public Machine(Symbol symbol){
        this.ID = "010101";
        this.symbol=symbol;
    }
    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }
}
