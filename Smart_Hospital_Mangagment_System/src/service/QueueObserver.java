package service;

import java.util.ArrayList;
import model.QueueEntry;

public interface QueueObserver {
    void onQueueChanged(ArrayList<QueueEntry> queueEntries);
}