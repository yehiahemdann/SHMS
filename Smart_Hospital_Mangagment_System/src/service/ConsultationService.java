package service;

import java.time.LocalDateTime;
import java.util.ArrayList;

import model.Appointment;
import model.AppointmentStatus;
import model.Consultation;
import storage.FileHandler;
import util.IdGenerator;

public class ConsultationService {
    private final ArrayList<Consultation> consultations;

    public ConsultationService() {
        consultations = FileHandler.loadConsultations();
    }

    public ArrayList<Consultation> getAllConsultations() {
        return new ArrayList<>(consultations);
    }

    public ArrayList<Consultation> getConsultationsForAppointment(String appointmentId) {
        ArrayList<Consultation> result = new ArrayList<>();
        if (appointmentId == null) return result;
        for (Consultation consultation : consultations)
            if (consultation.getAppointmentId().equalsIgnoreCase(appointmentId.trim()))
                result.add(consultation);
        return result;
    }

    public Consultation recordConsultation(String appointmentId, String symptoms,
                                           String vitalSigns, String diagnosis,
                                           String notes) {
        Appointment appointment = findAppointment(appointmentId);
        if (appointment == null)
            throw new IllegalArgumentException("Appointment was not found.");
        if (appointment.getStatus() != AppointmentStatus.IN_PROGRESS)
            throw new IllegalArgumentException(
                    "Start the appointment before recording a consultation.");
        if (symptoms == null || symptoms.trim().isEmpty())
            throw new IllegalArgumentException("Symptoms are required.");
        if (diagnosis == null || diagnosis.trim().isEmpty())
            throw new IllegalArgumentException("Diagnosis is required.");
        if (!getConsultationsForAppointment(appointmentId).isEmpty())
            throw new IllegalArgumentException(
                    "A consultation is already recorded for this appointment.");

        Consultation consultation = new Consultation(IdGenerator.generateId("CON"),
                appointmentId, symptoms.trim(), clean(vitalSigns), diagnosis.trim(),
                clean(notes), LocalDateTime.now());
        consultations.add(consultation);
        FileHandler.saveConsultations(consultations);
        return consultation;
    }

    public Consultation findConsultationById(String id) {
        if (id == null) return null;
        for (Consultation consultation : consultations)
            if (consultation.getId().equalsIgnoreCase(id.trim())) return consultation;
        return null;
    }

    private Appointment findAppointment(String id) {
        if (id == null) return null;
        for (Appointment appointment : FileHandler.loadAppointments())
            if (appointment.getId().equalsIgnoreCase(id.trim())) return appointment;
        return null;
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
