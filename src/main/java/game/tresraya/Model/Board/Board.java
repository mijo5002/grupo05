package game.tresraya.Model.Board;

@SuppressWarnings("unchecked")
public class Board<T> {
    private Cell<T>[][] cells;

    public Board() {
        cells = (Cell<T>[][]) new Cell[3][3];
        initializeBoard();
    }

    private void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                cells[i][j] = new Cell<>(i, j, null);
            }
        }
    }
    public Cell<T>getCell(int n, int m) {
        if(n>=0 && n<3 && m>=0 && m<3){
            return cells[n][m];
        }
        throw new IndexOutOfBoundsException("Coordenada fuera de rango (Rango: [0-2])");
    }
    public boolean isFull() {
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (cells[r][c].isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }
}
