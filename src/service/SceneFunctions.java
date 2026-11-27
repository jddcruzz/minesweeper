package service;

// Imports
import java.util.Map;
import java.util.HashMap;
import java.util.Scanner;
import java.util.function.Function;

// Local Imports
import system.game.GameHandler;
import util.GameConfig;
import util.Console;

public class SceneFunctions {

    // ATTRIBUTES
    private Scanner consoleIn;
    private GameHandler gameHdr;

	private final Map<String, Function<String, Boolean>> functionMap = new HashMap<>(Map.of(

		"menu", str -> {

            if (this.gameHdr == null) {return false;}

            boolean optionA = str.toLowerCase().equals("a");
            boolean optionC = str.toLowerCase().equals("c");

            // Start Game
            if (optionA) {

                this.gameHdr.start();
                System.out.println(this.gameHdr.readGameBoard());

            } else if (optionC) {
                //?
                return false;
            }

            return true;
		},

        "inGame", str -> {

            if (this.consoleIn == null) {return false;}

            boolean optionA = str.toLowerCase().equals("a");
            boolean optionB = str.toLowerCase().equals("b");

			// Reveal tile
            if (optionA) {

                // Ask the user for two integers
                int[] coordinate = Console.reqTwoIntegers(this.consoleIn, 0, Integer.MAX_VALUE);

				this.gameHdr.revealTile(
					coordinate[0],
					coordinate[1]
				);

			// Toggle flag
            } else if (optionB) {

				// Ask the user for two integers
				int[] coordinate = Console.reqTwoIntegers(this.consoleIn, 0, Integer.MAX_VALUE);

				this.gameHdr.toggleFlag(
					coordinate[0],
					coordinate[1]
				);
				
            }

            return true;
        },

        "config", str -> {

            if (this.consoleIn == null) {return false;}

			boolean optionA = str.toLowerCase().equals("a");
			boolean optionB = str.toLowerCase().equals("b");

			// Map size
			if (optionA) {

                // Ask the user for two integers
                int[] newSize = Console.reqTwoIntegers(this.consoleIn, 1, Integer.MAX_VALUE);
                GameConfig.setBoardSize(newSize[0], newSize[1]);

			// Mines count
			} else if (optionB) {

                int newVal = Console.reqInteger(this.consoleIn, 1, Integer.MAX_VALUE);
				GameConfig.setMinesCount(newVal);
			}
			
			return true;
		},

        "gameOver", str -> {

            if (this.consoleIn == null) {return false;}

            boolean optionA = str.toLowerCase().equals("a");
            if (optionA) {
                this.gameHdr.end();
                this.gameHdr.start();
            }

            return true;
        }
		
	));
	
    // CONSTRUCTOR
    public SceneFunctions(Scanner consoleIn) {
        this.consoleIn = consoleIn;
    }

    // METHODS
    public void loadGameHdr(GameHandler gameHdr) {
        this.gameHdr = gameHdr;
    }

    public boolean runFunction(String sceneTag, String output) {

        boolean containsScene = this.functionMap.containsKey(sceneTag);
        boolean functionOutput = true;

        if (containsScene) {
            var f = this.functionMap.get(sceneTag);
            functionOutput = f.apply(output);
        }

        return functionOutput;
    }
}
