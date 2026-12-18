package gui.support;

/** Lets one screen open another (e.g. the queue opens the consultation screen). */
public interface Navigator {
    void open(String screen);
}
