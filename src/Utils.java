import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Utility methods used throughout the project.
 */
public class Utils {

    /** Prints a formatted console header. */
    public static void printHeader(String title) {
        System.out.println();
        System.out.println("========================================");
        System.out.println(title);
        System.out.println("========================================");
    }

    /** Reads an integer safely from the user. */
    public static int readInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);

            try {
                int value = input.nextInt();
                input.nextLine(); // clear leftover newline
                return value;
            } catch (InputMismatchException e) {
                input.nextLine(); // clear invalid input
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    /** Reads an integer that must be between min and max (inclusive). */
    public static int readIntInRange(Scanner input, String prompt, int min, int max) {
        while (true) {
            int value = readInt(input, prompt);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("Please enter a number between " + min + " and " + max + ".");
        }
    }

    /** Reads a non-empty string from the user. */
    public static String readNonEmptyString(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be empty. Please try again.");
        }
    }
}
