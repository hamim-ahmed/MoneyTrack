package util;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

/**
 * Utility methods for working with dates.
 */
public final class DateUtil {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern(Constants.DATE_PATTERN);

    private DateUtil() {}

    public static LocalDate today() {
        return LocalDate.now();
    }

    public static String format(LocalDate date) {
        return date.format(FORMATTER);
    }

    public static LocalDate parse(String date) {
        return LocalDate.parse(date, FORMATTER);
    }

    public static int currentYear() {
        return LocalDate.now().getYear();
    }

    public static int currentMonth() {
        return LocalDate.now().getMonthValue();
    }

    public static YearMonth currentYearMonth() {
        return YearMonth.now();
    }
}
