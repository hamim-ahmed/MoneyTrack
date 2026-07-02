package util;

/**
 * Common validation methods used throughout the project.
 */
public final class ValidationUtil {

    private ValidationUtil() {}

    public static boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }

    public static boolean isPositiveAmount(double amount) {
        return amount > 0;
    }

    public static boolean isValidUsername(String username) {
        return !isEmpty(username) && username.length() >= 4;
    }

    public static boolean isValidPassword(String password) {
        return !isEmpty(password) && password.length() >= 4;
    }
}
