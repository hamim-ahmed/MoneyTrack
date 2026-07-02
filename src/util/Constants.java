package util;

/**
 * ------------------------------------------------------------
 * MoneyFlow - Personal Finance Tracker
 * ------------------------------------------------------------
 * Class: Constants
 *
 * Stores application-wide constant values.
 * ------------------------------------------------------------
 */
public final class Constants {

    private Constants() {}

    // Application Information
    public static final String APP_NAME = "MoneyFlow";
    public static final String APP_VERSION = "1.0";

    // Window Size
    public static final int APP_WIDTH = 1200;
    public static final int APP_HEIGHT = 700;

    // Data Folder
    public static final String DATA_FOLDER = "data/";

    // CSV Files
    public static final String USER_FILE = DATA_FOLDER + "users.csv";
    public static final String TRANSACTION_FILE = DATA_FOLDER + "transactions.csv";
    public static final String CATEGORY_FILE = DATA_FOLDER + "categories.csv";

    // Date Format
    public static final String DATE_PATTERN = "yyyy-MM-dd";

    // Default Admin
    public static final String DEFAULT_ADMIN_USERNAME = "admin";
    public static final String DEFAULT_ADMIN_PASSWORD = "admin123";
}
