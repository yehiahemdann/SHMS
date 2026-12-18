package service;

import java.util.ArrayList;
import model.QueueEntry;

public interface QueueOrderingStrategy {
    ArrayList<QueueEntry> order(ArrayList<QueueEntry> entries);
}