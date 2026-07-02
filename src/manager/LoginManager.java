package manager;

import model.User;

/**
 * ------------------------------------------------------------
 * MoneyFlow - Personal Finance Tracker
 * ------------------------------------------------------------
 * Class : LoginManager
 *
 * Handles user authentication.
 * ------------------------------------------------------------
 */
public class LoginManager {

    private final UserManager userManager;

    public LoginManager() {
        userManager = new UserManager();
    }

    /**
     * Authenticates a user.
     *
     * @param username User's username
     * @param password User's password
     * @return User object if login succeeds, otherwise null
     */
    public User login(String username, String password) {

        User user = userManager.findByUsername(username);

        if (user == null) {
            return null;
        }

        if (user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }

    /**
     * Checks whether a username exists.
     */
    public boolean usernameExists(String username) {
        return userManager.usernameExists(username);
    }
}
