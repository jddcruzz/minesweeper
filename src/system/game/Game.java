package system.game;

// Imports

// Local Imports
import service.SceneManager;
import util.GameConfig;

import java.util.Scanner;

public class Game {

    // ATTRIBUTES
    public final Scanner consoleIn = new Scanner(System.in);
    public GameHandler gameHdr;
    public SceneManager sceneMgr;

	public final String startPoint = "menu";
	public boolean gameRunning = false;


    // CONSTRUCTOR 
    public Game() {

        // Set up
        int[] boardSize = GameConfig.getBoardSize();

        this.gameHdr = new GameHandler(boardSize[0], boardSize[1]);
        this.sceneMgr = new SceneManager(this.gameHdr, this.consoleIn);
    }

    // METHODS
    public void start() {
		this.gameRunning = true;
        this.scenesLoop();
		
    }

	public void scenesLoop() {
		
		String currentScene = this.startPoint;

        while (this.gameRunning) {

            // output = {sceneReply, nextScene}
            var output = this.sceneMgr.once(currentScene);

            // Stops the loop if the function returns false
            this.gameRunning = this.sceneMgr.performFunction(currentScene, output[0]);

            // Game States
            String gameSt = this.gameHdr.checkGameState();
            boolean defeat = GameHandler.GAME_STATES.get(0).equals(gameSt);
            boolean win = GameHandler.GAME_STATES.get(1).equals(gameSt);

            if (win) {

                System.out.println("You win, only the landmines remain on the map!");
                currentScene = "gameOver";
            } else if (defeat) {

                System.out.println("You lost, you found a landmine!");
                currentScene = "gameOver";
            }

            // This saves the next scene
            boolean nextScene = (output[1] != null) && (!win && !defeat);
            if (nextScene) {
                currentScene = output[1];
            }

        }
	}

}
