package util;

public class ValidationUtil {

    public static boolean isValidEmail(String email) {
        return email != null &&
               email.contains("@") &&
               email.contains(".");
    }

    public static boolean isValidPassword(String password) {
        return password != null &&
               password.length() >= 4;
    }

    public static boolean isPositiveNumber(int number) {
        return number > 0;
    }

    public static boolean isPositiveAmount(double amount) {
        return amount > 0;
    }
}