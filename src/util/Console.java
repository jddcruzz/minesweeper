package util;

import java.util.Scanner;

public class Console {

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

}
