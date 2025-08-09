package game.tresraya.Model.Board;

public class Cell<T> {
    int n;
    int m;
    private T value;
    public Cell(int n, int m, T value){
        this.n=n;
        this.m=m;
        this.value=value;
    }
    public void setValue(T value) {
        this.value = value;
    }
    public T getValue() {
        return value;
    }
    public boolean isEmpty(){
        return value==null;
    }
}
