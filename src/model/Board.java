package model;

// Imports
import java.util.ArrayList;
import java.util.List;

// Local Imports
public class Board {

    // ATTRIBUTES
    protected int[] boardSize = {10, 10};
    protected List<List<Tile>> board = new ArrayList<>();

    public Board(int sx, int sy) {
        this.boardSize[0] = sx;
        this.boardSize[1] = sy;
    }

    // Board Methods
	public void setBoardSize(int x, int y) {
		this.boardSize[0] = x;
		this.boardSize[1] = y;
	}
	
	public int[] getBoardSize() {
		return this.boardSize;
	}
	
    public void constructBoard() {

        this.board.clear();

        for (int x = 0; x < this.boardSize[0]; x++) {

            this.board.add(x, new ArrayList<>());

            for (int y = 0; y < this.boardSize[1]; y++) {

                var list = this.board.get(x);
                var tile = new Tile();

                tile.setVisibility(false);
                list.add(tile);

            }
        }

    }

    public void clearBoard() {

        if (this.board == null) {
            return;
        }

        for (List<Tile> list : this.board) {

            for (Tile tile : list) {

                tile.setNearbyTraps(0);
                tile.setTrap(false);
                tile.setFlag(false);
                tile.setVisibility(false);

            }
        }

    }

    public StringBuilder read() {

        StringBuilder mapASCII = new StringBuilder();
        int tileLength = Tile.ASCII_TEMPLATE.length();

        // NEW VERSION THAT DOES NOT DEPEND ON THE LENGTH OF THE TEXT STRING TO SEPARATE THE ROWS
        for (int x = 0; x < this.boardSize[0]; x++) {

            var list = this.board.get(x);
            if (list == null) {continue;}

            // Add the tiles to the mapASCII
            for (int y = 0; y < this.boardSize[1]; y++) {

                var tile = list.get(y);
                String tileASCII;

                if (tile == null) {continue;}

                tileASCII = tile.getASCII();
                mapASCII.append(tileASCII);

            }

            // Skip the line
            mapASCII.append("\n");

        }

        return mapASCII;
    }

    // Tile Operations
    public void addTrap(int x, int y) {

        if (!this.validateTile(x, y)) {
            return;
        }

        var list = this.board.get(x);
        var tile = list.get(y);

        if (tile.trapState()) {
            return;
        }

        tile.setTrap(true);


        // Updates the nearby Tiles
        for (int x1 = x - 1; x1 <= x + 1; x1++) {

            if (x1 < 0 || x1 >= this.boardSize[0]) {
                continue;
            }
            var list1 = this.board.get(x1);

            for (int y1 = y - 1; y1 <= y + 1; y1++) {

                if (y1 < 0 || y1 >= this.boardSize[1]) {
                    continue;
                }

                var neighbor = list1.get(y1);
                neighbor.setNearbyTraps(neighbor.getNearbyTraps() + 1);

            }
        }

    }

    public void removeTrap(int x, int y) {

        if (!this.validateTile(x, y)) {
            return;
        }

        var list = this.board.get(x);
        var tile = list.get(y);

        if (!tile.trapState()) {
            return;
        }

        tile.setTrap(false);

        // Updates the nearby tiles
        for (int x1 = x - 1; x1 <= x + 1; x1++) {

            if (x1 < 0 || x1 >= this.boardSize[0]) {
                continue;
            }
            var list1 = this.board.get(x1);

            for (int y1 = y - 1; y1 <= y + 1; y1++) {

                if (y1 < 0 || y1 >= this.boardSize[1]) {
                    continue;
                }
                var neighbor = list1.get(y1);

                if (neighbor.getNearbyTraps() > 0) {
                    int newTraps = neighbor.getNearbyTraps() - 1;
                    neighbor.setNearbyTraps(newTraps);
                }

            }
        }

    }

    public Tile getTile(int x, int y) {
        if (!validateTile(x, y)) {
            return null;
        }

        var list = this.board.get(x);

        return list.get(y);
    }

    // Private Methods
    private boolean validateTile(int x, int y) {

        if (x < 0 || y < 0) {
            return false;
        }
        return x < this.boardSize[0] && y < this.boardSize[1];

    }

};
