package service;

import java.util.ArrayList;

import model.User;
import model.UserRole;
import storage.FileHandler;
import util.IdGenerator;

public class AuthenticationService {

    private final ArrayList<User> users;

    public AuthenticationService() {
        users = FileHandler.loadUsers();
    }

    public User login(String username, String password) {
        if (username == null || password == null) {
            return null;
        }

        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username.trim())
                    && user.getPassword().equals(password)) {
                return user;
            }
        }

        return null;
    }

    public User addUser(String username, String password, UserRole role) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username is required.");
        }

        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password is required.");
        }

        if (role == null) {
            throw new IllegalArgumentException("User role is required.");
        }

        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username.trim())) {
                throw new IllegalArgumentException("That username already exists.");
            }
        }

        User user = new User(
                IdGenerator.generateId("USR"),
                username.trim(),
                password,
                role
        );

        users.add(user);
        FileHandler.saveUsers(users);

        return user;
    }

    public ArrayList<User> getAllUsers() {
        return new ArrayList<>(users);
    }
}
