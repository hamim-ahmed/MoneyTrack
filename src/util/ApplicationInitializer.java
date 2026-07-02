package util;

import manager.UserManager;
import model.User;
import model.enums.UserRole;

import java.io.File;

/**
 * ------------------------------------------------------------
 * MoneyFlow
 * Application Initializer
 * ------------------------------------------------------------
 * Creates required folders/files and ensures
 * a default administrator account exists.
 * ------------------------------------------------------------
 */
public class ApplicationInitializer {

    /**
     * Application startup.
     */
    public static void initialize() {

        createDataDirectory();

        createDefaultAdmin();

    }

    /**
     * Creates data directory if missing.
     */
    private static void createDataDirectory() {

        File folder = new File("data");

        if (!folder.exists()) {

            folder.mkdirs();

        }

    }

    /**
     * Creates the default administrator.
     */
    private static void createDefaultAdmin() {

        UserManager userManager = new UserManager();

        if (userManager.findByUsername("admin") != null) {

            return;

        }

        User admin = new User();

        admin.setFullName("System Administrator");

        admin.setUsername("admin");

        admin.setPassword("admin123");

        admin.setRole(UserRole.ADMIN);

        userManager.addUser(admin);

    }

}