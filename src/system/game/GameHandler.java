package system.game;

// Imports

// Local Imports
import util.GameConfig;
import model.Board;
import model.Tile;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;

public class GameHandler {

    // STATIC
    public static final List<String> GAME_STATES = List.of(
        "defeat",
        "win"
    );

    // ATTRIBUTES
    private final Board gameBoard;
    private String gameState;
    private int localMineCount;

    // CONSTRUCTOR
    public GameHandler(int sx, int sy) {
        this.gameBoard = new Board(sx, sy);
		this.gameBoard.constructBoard();
    }

    // METHODS
    public void start() {

        this.setUp();

    }

    public void end() {
        // Reset the game state
        this.gameState = null;
    }

	private void setUp() {

		int[] boardSize = GameConfig.getBoardSize();
        int minesPlaced = 0;

        // Update the map size and the number of mines according to the game settings
		this.localMineCount = Math.min(
			GameConfig.getMinesCount(),
			boardSize[0] * boardSize[1]
		);
        this.gameBoard.setBoardSize(boardSize[0], boardSize[1]);
        this.gameBoard.constructBoard();

        // Place the mines on the map
		while (minesPlaced < this.localMineCount) {
			
			int rnX = (int) (Math.random() * boardSize[0]);
			int rnY = (int) (Math.random() * boardSize[1]);
			var tile = this.gameBoard.getTile(rnX, rnY);

			if (tile != null) {

				if (tile.trapState()) {continue;}

                this.gameBoard.addTrap(rnX, rnY);
				minesPlaced += 1;
				
			}
		}
	}

    // In game Methods
    public StringBuilder readGameBoard() {
        return this.gameBoard.read();
    }

    public String checkGameState() {

		// States
        String defeat = GameHandler.GAME_STATES.get(0);
        String win = GameHandler.GAME_STATES.get(1);

        int[] boardSize = this.gameBoard.getBoardSize();
        int hiddenTiles = 0;
        String state = null;

        for (int x = 0; x < boardSize[0]; x++) {
			
            for (int y = 0; y < boardSize[1]; y++) {

                var tile = this.gameBoard.getTile(x, y);
                if (tile == null) {continue;}

                // 1. If the trap was found
                boolean trapFound = tile.trapState() && tile.isVisible();
                if (trapFound) {
                    state = defeat;
                    break;
                }

                // 2. Counts the hidden tiles
                boolean hiddenTile = !tile.isVisible();
                if (hiddenTile) {
                    hiddenTiles++;
                }
            }

            // Breaks if a trap is found
            if (defeat.equals(state)) {
                break;
            }
        }

        //System.out.println(hiddenTraps + " " + this.localMineCount);
        // Wins when all cells are uncovered, except for those that contain mines
        boolean victory = !defeat.equals(state) && (hiddenTiles == this.localMineCount);
        if (victory) {
            state = win;
        }

        return state;
    }
	
    public void revealTile(int x, int y) {

        // Reveal the first tile
        List<int[]> nearbyTiles = new ArrayList<>();
		Set<Tile> visitedTiles = new HashSet<>();

        int[] first = {x, y};
        nearbyTiles.addLast(first);

        while (!nearbyTiles.isEmpty()) {

            int[] crd = nearbyTiles.getLast();
            var tile = this.gameBoard.getTile(crd[0], crd[1]);
			
            if (tile == null || visitedTiles.contains(tile)) {
				nearbyTiles.removeLast();
				continue;
			}

			visitedTiles.add(tile);
            tile.setVisibility(true);

            if (tile.getNearbyTraps() == 0) {

                for (int x1 = crd[0] -1; x1 <= crd[0] +1; x1++) {
                    for (int y1 = crd[1] -1; y1 <= crd[1] +1; y1++) {

                        var neighbor = this.gameBoard.getTile(x1, y1);
                        int[] crd2 = {x1, y1};

                        if (neighbor == null || neighbor.trapState() || visitedTiles.contains(neighbor)) {continue;}
                        nearbyTiles.addLast(crd2);

                    }
                }
            }

            nearbyTiles.removeLast();
        }

		System.out.println(this.readGameBoard());

    }

    public void toggleFlag(int x, int y) {

        var tile = this.gameBoard.getTile(x, y);
        boolean flag = false;

        if (tile == null) {
            return;
        }

        flag = tile.isFlagged();
        tile.setFlag(!flag);

		System.out.println(this.readGameBoard());

    }
}
