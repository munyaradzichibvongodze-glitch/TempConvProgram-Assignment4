import java.util.Scanner;

/**
 * Simple console temperature conversion program.
 * Options:
 * 1. Celsius to Fahrenheit
 * 2. Fahrenheit to Celsius
 * 3. Celsius to Kelvin
 * 4. Exit
 */
public class TempConvProgram {

    private static final int MENU_OPTION_CELSIUS_TO_FAHRENHEIT = 1;
    private static final int MENU_OPTION_FAHRENHEIT_TO_CELSIUS = 2;
    private static final int MENU_OPTION_CELSIUS_TO_KELVIN = 3;
    private static final int MENU_OPTION_EXIT = 4;

    private static final double FAHRENHEIT_FREEZING_POINT = 32.0;
    private static final double FAHRENHEIT_SCALE_FACTOR = 9.0 / 5.0;
    private static final double CELSIUS_SCALE_FACTOR = 5.0 / 9.0;
    private static final double KELVIN_OFFSET = 273.15;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome! temp conv app");

        while (true) {
            printMenu();
            int userChoice = readMenuChoice(scanner);

            if (userChoice == MENU_OPTION_EXIT) {
                System.out.println("bye");
                break;
            }

            handleConversionOption(scanner, userChoice);
            System.out.println();
        }

        scanner.close();
    }


    public static double convertCelsiusToFahrenheit(double celsius) {
        return celsius * FAHRENHEIT_SCALE_FACTOR + FAHRENHEIT_FREEZING_POINT;
    }

    public static double convertFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - FAHRENHEIT_FREEZING_POINT) * CELSIUS_SCALE_FACTOR;
    }

    public static double convertCelsiusToKelvin(double celsius) {
        return celsius + KELVIN_OFFSET;
    }

    private static void handleConversionOption(Scanner scanner, int userChoice) {
        switch (userChoice) {
            case MENU_OPTION_CELSIUS_TO_FAHRENHEIT:
                handleCelsiusToFahrenheit(scanner);
                break;
            case MENU_OPTION_FAHRENHEIT_TO_CELSIUS:
                handleFahrenheitToCelsius(scanner);
                break;
            case MENU_OPTION_CELSIUS_TO_KELVIN:
                handleCelsiusToKelvin(scanner);
                break;
            default:

                System.out.println("Unexpected error. Please try again.");
        }
    }

    private static void handleCelsiusToFahrenheit(Scanner scanner) {
        double celsius = readTemperature(scanner, "enter t: ");
        double result = convertCelsiusToFahrenheit(celsius);
        System.out.println("res=" + result);
    }

    private static void handleFahrenheitToCelsius(Scanner scanner) {
        double fahrenheit = readTemperature(scanner, "enter t: ");
        double result = convertFahrenheitToCelsius(fahrenheit);
        System.out.println("res=" + result);
    }

    private static void handleCelsiusToKelvin(Scanner scanner) {
        double celsius = readTemperature(scanner, "enter cel: ");
        double result = convertCelsiusToKelvin(celsius);
        System.out.println(result);
    }

    private static void printMenu() {
        System.out.println("1 convert C to F");
        System.out.println("2 convert F to C");
        System.out.println("3 convert C to K");
        System.out.println("4 exit");
    }

    private static int readMenuChoice(Scanner scanner) {
        while (true) {
            System.out.print("Enter your choice (1 to 4): ");

            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                scanner.nextLine();

                if (choice >= MENU_OPTION_CELSIUS_TO_FAHRENHEIT && choice <= MENU_OPTION_EXIT) {
                    return choice;
                }

                System.out.println("Invalid choice. Please enter a number between 1 and 4.");
            } else {
                System.out.println("Invalid input. Please enter a whole number between 1 and 4.");
                scanner.nextLine();
            }
        }
    }

    private static double readTemperature(Scanner scanner, String promptMessage) {
        while (true) {
            System.out.print(promptMessage);

            if (scanner.hasNextDouble()) {
                double temperature = scanner.nextDouble();
                scanner.nextLine();
                return temperature;
            } else {
                System.out.println("Invalid temperature. Please enter a numeric value.");
                scanner.nextLine();
            }
        }
    }
}
