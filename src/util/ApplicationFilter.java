package util;

import java.time.LocalDate;

public class ApplicationFilter {

    private static LocalDate fromDate;

    private static LocalDate toDate;

    public static void setDateRange(
            LocalDate from,
            LocalDate to) {

        fromDate = from;
        toDate = to;
    }

    public static LocalDate getFromDate() {

        return fromDate;

    }

    public static LocalDate getToDate() {

        return toDate;

    }

    public static boolean hasFilter() {

        return fromDate != null && toDate != null;

    }

    public static void clear() {

        fromDate = null;

        toDate = null;

    }

}