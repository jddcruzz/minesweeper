package util;

import java.util.Map;
import java.util.Scanner;

public class Console {

    // STATIC
    public static final Map<String, String> COLOR_CODES = Map.of(

        "reset", "\033[0m",
        "blue", "\033[34m",
        "green", "\033[32m",
        "red", "\033[31m",
        "darkBlue", "\033[38;2;0;0;139m",
        "darkRed", "\033[38;2;139;0;0m",
        "cyan", "\033[36m",
        "black", "\033[38;2;80;80;80m",
        "gray", "\033[38;2;128;128;128m",
        "yellow", "\033[33m"

    );

    public static final Map<Integer, String> COLOR_MAP = Map.of(
        0, "reset",
        1, "blue",
        2, "green",
        3, "red",
        4, "darkBlue",
        5, "darkRed",
        6, "cyan",
        7, "black",
        8, "gray"
    );

    // METHODS
    public static int[] reqTwoIntegers(Scanner consoleIn) {
        return Console.reqTwoIntegers(consoleIn, null, null);
    }

    public static int[] reqTwoIntegers(Scanner consoleIn, Integer min, Integer max) {

        int[] coordinate = {0, 0};
        boolean crdObtained = false;

        while (!crdObtained) {

            try {

                String[] numbers;
                String reply;

                // This looks for two numbers separated by a comma, there may be spaces before or after the comma
                System.out.println("Enter the values separated by a comma, like this: (w, h)");
                reply = consoleIn.findInLine("-?\\d+\\s*,\\s*-?\\d+");
                consoleIn.nextLine();

                // Removes the spaces from the text (if reply == null catch a NullPointerException)
                reply = reply.replaceAll("\\s+", "");

                numbers = reply.split(",", 2);
                coordinate[0] = Integer.parseInt(numbers[0]);
                coordinate[1] = Integer.parseInt(numbers[1]);

                crdObtained = true;

                // If any number is out of range
                boolean hasLimits = min != null && max != null;
                if (hasLimits) {

                    boolean outOfRange =
                        (coordinate[0] < min || coordinate[1] < min) ||
                        (coordinate[0] > max || coordinate[1] > max);

                    if (outOfRange) {
                        crdObtained = false;
                        String msg = String.format("The values must be between %d and %d", min, max);
                        System.out.println(msg);
                    }

                }

            } catch (NullPointerException e) {
                System.out.println("Please enter the values in the specified format!");
            } catch (NumberFormatException e) {
				System.out.println("The number you entered is too long!");
			}
        }

        return coordinate;
    }

    public static int reqInteger(Scanner consoleIn) {
        return Console.reqInteger(consoleIn, null, null);
    }

    public static int reqInteger(Scanner consoleIn, Integer min, Integer max) {

        Integer value = null;

        while (value == null) {
            try {

                System.out.println("Enter the number's value: ");

                // This clears the Scanner buffer
                value = consoleIn.nextInt();
                consoleIn.nextLine();

                boolean hasLimits = min != null && max != null;
                boolean success =  !hasLimits || (value >= min && value <= max);
                
                if (!success) {
                    value = null;
                    String msg = String.format("The value must be between %d and %d", min, max);
                    System.out.println(msg);
                }

            } catch (Exception e) {

                consoleIn.nextLine();
                System.out.println("Please enter a valid integer!");

            }
        }

        return value;
    }

    public static String setColor(int number) {
        String color = Console.COLOR_MAP.getOrDefault(number, "reset");
        return Console.setColor(Integer.toString(number), color);
    }

    public static String setColor(String msj, String color) {

        String newMsj = null;
        String code = null;
        String reset = Console.COLOR_CODES.get("reset");
        boolean containsKey = Console.COLOR_CODES.containsKey(color);

        if (!containsKey) {return newMsj;}

        code = Console.COLOR_CODES.get(color);
        newMsj = code + msj + reset;

        return newMsj;
    }

}
