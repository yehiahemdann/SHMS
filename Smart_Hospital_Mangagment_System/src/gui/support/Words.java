package gui.support;

import model.UserRole;

/** Readable names for enum values shown on screen. */
public final class Words {

    private Words() {
    }

    public static String role(UserRole role) {
        if (role == null) {
            return "";
        }
        String s = role.name().toLowerCase();
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }
}
