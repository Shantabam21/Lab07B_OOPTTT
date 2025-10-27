public class Board {
    private TTTTile[][] tiles;

    public Board(TTTTile[][] tiles) {
        this.tiles = tiles;
    }

    public TTTTile getTile(int row, int col) {
        return tiles[row][col];
    }

    public void updateTile(int row, int col, String symbol) {
        tiles[row][col].setState(symbol);
        tiles[row][col].setText(symbol);
    }

    public void clearBoard() {
        for (int row = 0; row < tiles.length; row++) {
            for (int col = 0; col < tiles[row].length; col++) {
                tiles[row][col].setState("");
                tiles[row][col].setText("");
            }
        }
    }

    public boolean isTileEmpty(int row, int col) {
        return tiles[row][col].getState().equals("");
    }

}
