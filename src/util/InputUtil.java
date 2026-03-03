package util;

import java.util.Scanner;

public class InputUtil {

    private static final Scanner scanner = new Scanner(System.in);

    public static int getInt(String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid number. Try again.");
            scanner.next();
            System.out.print(message);
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    public static double getDouble(String message) {
        System.out.print(message);
        while (!scanner.hasNextDouble()) {
            System.out.println("Invalid number. Try again.");
            scanner.next();
            System.out.print(message);
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }

    public static String getString(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }
}