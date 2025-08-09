package game.tresraya.Model.Board;
import game.tresraya.Model.Actors.Player;

public class Turn<T> {
    Player player;
    Cell<T> cell;
    public Turn(Player player, Cell<T> cell){
        this.player = player;
        this.cell = cell;
    }
    public boolean setMark(T value){
        if(cell.isEmpty()){
            cell.setValue(value);
            return true;
        }
        return false;
    }
    public Cell<T> getCell() {
        return cell;
    }
    public Player getPlayer() {
        return player;
    }
}
