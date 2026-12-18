package gui.support;

import java.awt.Component;
import java.awt.Window;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 * One place for user feedback. Screens call Ui.run(...) around an action:
 * validation problems become a friendly warning, anything unexpected becomes
 * an error message, and the program never crashes.
 */
public final class Ui {

    private Ui() {
    }

    /** An action that may fail with an exception. */
    public interface Action {
        void run() throws Exception;
    }

    /** Runs the action and turns any failure into a dialog. Returns true on success. */
    public static boolean run(Component parent, Action action) {
        try {
            action.run();
            return true;
        } catch (IllegalArgumentException | IllegalStateException e) {
            warn(parent, e.getMessage());
        } catch (SecurityException e) {
            JOptionPane.showMessageDialog(parent, e.getMessage(), "Not allowed", JOptionPane.WARNING_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent,
                    "The operation could not be completed.\n" + e.getMessage(),
                    "Something went wrong", JOptionPane.ERROR_MESSAGE);
        }
        return false;
    }

    public static void warn(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Please check", JOptionPane.WARNING_MESSAGE);
    }

    public static boolean confirm(Component parent, String message) {
        return JOptionPane.showConfirmDialog(parent, message, "Please confirm",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
    }

    /** Short success message in the main window header (or a dialog if there is none). */
    public static void success(Component parent, String message) {
        Window w = parent instanceof Window ? (Window) parent : SwingUtilities.getWindowAncestor(parent);
        while (w != null && !(w instanceof Notifier)) {
            w = w.getOwner();
        }
        if (w != null) {
            ((Notifier) w).showNotice(message);
        } else {
            JOptionPane.showMessageDialog(parent, message, "Done", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /** Implemented by the main window, which shows success messages in its header. */
    public interface Notifier {
        void showNotice(String message);
    }
}
