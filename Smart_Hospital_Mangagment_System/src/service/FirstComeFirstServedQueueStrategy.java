package service;

import java.util.ArrayList;
import java.util.Comparator;
import model.QueueEntry;

public class FirstComeFirstServedQueueStrategy
        implements QueueOrderingStrategy {

    @Override
    public ArrayList<QueueEntry> order(ArrayList<QueueEntry> entries) {
        entries.sort(Comparator.comparing(QueueEntry::getCheckInTime));
        return entries;
    }
}