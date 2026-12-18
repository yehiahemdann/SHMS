package service;

import java.util.ArrayList;
import java.util.Comparator;
import model.QueueEntry;

public class PriorityFirstQueueStrategy implements QueueOrderingStrategy {

    @Override
    public ArrayList<QueueEntry> order(ArrayList<QueueEntry> entries) {
        entries.sort(Comparator
                .comparing(QueueEntry::isPriority).reversed()
                .thenComparing(QueueEntry::getCheckInTime));

        return entries;
    }
}