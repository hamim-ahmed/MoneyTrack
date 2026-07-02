package manager;

import model.User;

import java.util.ArrayList;
import java.util.List;

/**
 * ------------------------------------------------------------
 * MoneyFlow - Personal Finance Tracker
 * ------------------------------------------------------------
 * Class : UserManager
 *
 * Handles all user-related business logic.
 * CSV operations are delegated to CSVManager.
 * ------------------------------------------------------------
 */
public class UserManager {

    private final CSVManager csvManager;

    public UserManager() {
        csvManager = new CSVManager();
    }

    /**
     * Returns all users.
     */
    public List<User> getAllUsers() {
        return csvManager.loadUsers();
    }

    /**
     * Saves all users.
     */
    private void saveAllUsers(List<User> users) {
        csvManager.saveUsers(users);
    }

    /**
     * Adds a new user.
     */
    public boolean addUser(User user) {

        List<User> users = getAllUsers();

        if (usernameExists(user.getUsername())) {
            return false;
        }

        user.setId(getNextUserId(users));
        users.add(user);

        saveAllUsers(users);

        return true;
    }

    /**
     * Updates an existing user.
     */
    public boolean updateUser(User updatedUser) {

        List<User> users = getAllUsers();

        for (int i = 0; i < users.size(); i++) {

            if (users.get(i).getId() == updatedUser.getId()) {

                users.set(i, updatedUser);
                saveAllUsers(users);
                return true;
            }
        }

        return false;
    }

    /**
     * Deletes a user by ID.
     */
    public boolean deleteUser(int userId) {

        List<User> users = getAllUsers();

        boolean removed = users.removeIf(user -> user.getId() == userId);

        if (removed) {
            saveAllUsers(users);
        }

        return removed;
    }

    /**
     * Finds a user by username.
     */
    public User findByUsername(String username) {

        for (User user : getAllUsers()) {

            if (user.getUsername().equalsIgnoreCase(username)) {
                return user;
            }
        }

        return null;
    }

    /**
     * Checks whether a username already exists.
     */
    public boolean usernameExists(String username) {
        return findByUsername(username) != null;
    }

    /**
     * Generates the next available user ID.
     */
    private int getNextUserId(List<User> users) {

        int maxId = 0;

        for (User user : users) {
            if (user.getId() > maxId) {
                maxId = user.getId();
            }
        }

        return maxId + 1;
    }

    /**
     * Returns only member users.
     */
    public List<User> getMembers() {

        List<User> members = new ArrayList<>();

        for (User user : getAllUsers()) {

            if (user.getRole().name().equals("MEMBER")) {
                members.add(user);
            }
        }

        return members;
    }
}
