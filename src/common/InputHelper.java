package common;
import java.util.Scanner;

public class InputHelper {

    private static Scanner sc = new Scanner(System.in);
    public static String readLine(String message) {

        System.out.print(message);
        return sc.nextLine();
    }
public static int readInt(String message) {

        while (true) {

            try {

                System.out.print(message);
                int value = Integer.parseInt(sc.nextLine());

                return value;

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number!");
            }
        }
    }
    public static double readDouble(String message) {

        while (true) {

            try {

                System.out.print(message);
                double value = Double.parseDouble(sc.nextLine());

                return value;

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid amount!");
            }
        }
    }

    
    public static int readIntInRange(
            String message, int min, int max) {

        while (true) {

            int value = readInt(message);

            if (value >= min && value <= max) {

                return value;

            } else {

                System.out.println(
                    "Enter a number between " + min + " and " + max
                );
            }
        }
    }
}
