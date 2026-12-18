package gui.support;

import model.User;
import model.UserRole;

/** The user signed in to one main window. */
public class Session {

    private final User user;

    public Session(User user) {
        if (user == null) {
            throw new IllegalArgumentException("A signed-in user is required.");
        }
        this.user = user;
    }

    public User getUser() {
        return user;
    }

    public UserRole getRole() {
        return user.getRole();
    }

    public boolean is(UserRole... roles) {
        for (UserRole r : roles) {
            if (user.getRole() == r) {
                return true;
            }
        }
        return false;
    }

    /** Throws when the user's role may not do this, e.g. a pharmacist booking appointments. */
    public void require(String action, UserRole... roles) {
        if (!is(roles)) {
            throw new SecurityException("Your role (" + Words.role(user.getRole()) + ") cannot " + action + ".");
        }
    }
}
