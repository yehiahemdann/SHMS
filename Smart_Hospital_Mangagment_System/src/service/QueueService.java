package service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

import model.Appointment;
import model.AppointmentStatus;
import model.QueueEntry;
import model.QueueStatus;
import storage.FileHandler;
import util.IdGenerator;

public class QueueService {

    private final ArrayList<QueueEntry> queueEntries;
    private final ArrayList<QueueObserver> observers;
    private final QueueOrderingStrategy orderingStrategy;

    public QueueService() {
        this(new PriorityFirstQueueStrategy());
    }

    public QueueService(QueueOrderingStrategy orderingStrategy) {
        if (orderingStrategy == null) {
            throw new IllegalArgumentException(
                    "Queue ordering strategy is required.");
        }

        this.orderingStrategy = orderingStrategy;
        this.queueEntries = FileHandler.loadQueueEntries();
        this.observers = new ArrayList<>();
    }

    public void addObserver(QueueObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(QueueObserver observer) {
        observers.remove(observer);
    }

    public ArrayList<QueueEntry> getAllEntries() {
        return new ArrayList<>(queueEntries);
    }

    public ArrayList<QueueEntry> getWaitingEntries() {
        ArrayList<QueueEntry> waiting = new ArrayList<>();

        for (QueueEntry entry : queueEntries) {
            if (entry.getStatus() == QueueStatus.WAITING) {
                waiting.add(entry);
            }
        }

        return orderingStrategy.order(waiting);
    }

    public QueueEntry checkIn(String appointmentId, boolean priority) {
        ArrayList<Appointment> appointments = FileHandler.loadAppointments();
        Appointment appointment = findAppointment(appointments, appointmentId);

        if (appointment == null) {
            throw new IllegalArgumentException("Appointment was not found.");
        }

        if (appointment.getStatus() != AppointmentStatus.BOOKED) {
            throw new IllegalArgumentException(
                    "Only booked appointments can check in.");
        }

        if (findQueueEntryByAppointmentId(appointmentId) != null) {
            throw new IllegalArgumentException(
                    "This appointment is already in the queue.");
        }

        QueueEntry entry = new QueueEntry(
                IdGenerator.generateId("QUE"),
                appointmentId,
                getNextTokenNumber(),
                QueueStatus.WAITING,
                priority,
                LocalDateTime.now()
        );

        queueEntries.add(entry);
        appointment.setStatus(AppointmentStatus.CHECKED_IN);

        FileHandler.saveQueueEntries(queueEntries);
        FileHandler.saveAppointments(appointments);
        notifyObservers();

        return entry;
    }

    public QueueEntry callNext() {
        ArrayList<QueueEntry> waiting = getWaitingEntries();

        if (waiting.isEmpty()) {
            return null;
        }

        QueueEntry next = waiting.get(0);
        next.setStatus(QueueStatus.CALLED);
        FileHandler.saveQueueEntries(queueEntries);
        notifyObservers();

        return next;
    }

    public boolean startConsultation(String queueEntryId) {
        QueueEntry entry = findQueueEntryById(queueEntryId);

        if (entry == null || entry.getStatus() != QueueStatus.CALLED) {
            return false;
        }

        ArrayList<Appointment> appointments = FileHandler.loadAppointments();
        Appointment appointment =
                findAppointment(appointments, entry.getAppointmentId());

        if (appointment == null
                || appointment.getStatus() != AppointmentStatus.CHECKED_IN) {
            return false;
        }

        entry.setStatus(QueueStatus.IN_CONSULTATION);
        appointment.setStatus(AppointmentStatus.IN_PROGRESS);

        FileHandler.saveQueueEntries(queueEntries);
        FileHandler.saveAppointments(appointments);
        notifyObservers();

        return true;
    }

    public boolean markSkipped(String queueEntryId) {
        QueueEntry entry = findQueueEntryById(queueEntryId);

        if (entry == null || entry.getStatus() != QueueStatus.CALLED) {
            return false;
        }

        ArrayList<Appointment> appointments = FileHandler.loadAppointments();
        Appointment appointment =
                findAppointment(appointments, entry.getAppointmentId());

        entry.setStatus(QueueStatus.SKIPPED);

        if (appointment != null) {
            appointment.setStatus(AppointmentStatus.NO_SHOW);
            FileHandler.saveAppointments(appointments);
        }

        FileHandler.saveQueueEntries(queueEntries);
        notifyObservers();

        return true;
    }

    public boolean completeQueueEntry(String queueEntryId) {
        QueueEntry entry = findQueueEntryById(queueEntryId);

        if (entry == null
                || entry.getStatus() != QueueStatus.IN_CONSULTATION) {
            return false;
        }

        ArrayList<Appointment> appointments = FileHandler.loadAppointments();
        Appointment appointment =
                findAppointment(appointments, entry.getAppointmentId());

        if (appointment == null) {
            return false;
        }

        entry.setStatus(QueueStatus.COMPLETED);
        appointment.setStatus(AppointmentStatus.COMPLETED);

        FileHandler.saveQueueEntries(queueEntries);
        FileHandler.saveAppointments(appointments);
        notifyObservers();

        return true;
    }

    private void notifyObservers() {
        ArrayList<QueueEntry> currentEntries =
                new ArrayList<>(queueEntries);

        for (QueueObserver observer : observers) {
            observer.onQueueChanged(currentEntries);
        }
    }

    private int getNextTokenNumber() {
        int highestTokenToday = 0;
        LocalDate today = LocalDate.now();

        for (QueueEntry entry : queueEntries) {
            if (entry.getCheckInTime() != null
                    && entry.getCheckInTime().toLocalDate().equals(today)) {
                highestTokenToday = Math.max(
                        highestTokenToday,
                        entry.getTokenNumber()
                );
            }
        }

        return highestTokenToday + 1;
    }

    private QueueEntry findQueueEntryById(String id) {
        if (id == null) {
            return null;
        }

        for (QueueEntry entry : queueEntries) {
            if (entry.getId().equalsIgnoreCase(id.trim())) {
                return entry;
            }
        }

        return null;
    }

    private QueueEntry findQueueEntryByAppointmentId(String appointmentId) {
        if (appointmentId == null) {
            return null;
        }

        for (QueueEntry entry : queueEntries) {
            if (entry.getAppointmentId()
                    .equalsIgnoreCase(appointmentId.trim())) {
                return entry;
            }
        }

        return null;
    }

    private Appointment findAppointment(ArrayList<Appointment> appointments,
                                        String appointmentId) {
        if (appointmentId == null) {
            return null;
        }

        for (Appointment appointment : appointments) {
            if (appointment.getId()
                    .equalsIgnoreCase(appointmentId.trim())) {
                return appointment;
            }
        }

        return null;
    }
}