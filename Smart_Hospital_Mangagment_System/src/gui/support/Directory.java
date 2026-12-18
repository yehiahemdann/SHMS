package gui.support;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import model.Appointment;
import model.Consultation;
import model.Doctor;
import model.Invoice;
import model.Medication;
import model.Patient;
import model.Prescription;
import model.QueueEntry;
import storage.FileHandler;

/**
 * A read-only snapshot of all records, loaded once per screen refresh, so a
 * table can show names instead of IDs (patient name for an appointment, etc.).
 */
public class Directory {

    private final Map<String, Patient> patients = new LinkedHashMap<>();
    private final Map<String, Doctor> doctors = new LinkedHashMap<>();
    private final Map<String, Appointment> appointments = new LinkedHashMap<>();
    private final Map<String, Medication> medications = new LinkedHashMap<>();
    private final List<Consultation> consultations;
    private final List<Prescription> prescriptions;
    private final List<Invoice> invoices;
    private final List<QueueEntry> queue;

    public Directory() {
        for (Patient p : FileHandler.loadPatients()) {
            patients.put(p.getId(), p);
        }
        for (Doctor d : FileHandler.loadDoctors()) {
            doctors.put(d.getId(), d);
        }
        for (Appointment a : FileHandler.loadAppointments()) {
            appointments.put(a.getId(), a);
        }
        for (Medication m : FileHandler.loadMedications()) {
            medications.put(m.getId(), m);
        }
        consultations = FileHandler.loadConsultations();
        prescriptions = FileHandler.loadPrescriptions();
        invoices = FileHandler.loadInvoices();
        queue = FileHandler.loadQueueEntries();
    }

    public Patient patient(String id) {
        return id == null ? null : patients.get(id);
    }

    public Doctor doctor(String id) {
        return id == null ? null : doctors.get(id);
    }

    public Appointment appointment(String id) {
        return id == null ? null : appointments.get(id);
    }

    public Medication medication(String id) {
        return id == null ? null : medications.get(id);
    }

    public String patientName(String id) {
        Patient p = patient(id);
        return p == null ? "(unknown " + id + ")" : p.getName();
    }

    public String doctorName(String id) {
        Doctor d = doctor(id);
        return d == null ? "(unknown " + id + ")" : "Dr. " + d.getName();
    }

    public String medicationName(String id) {
        Medication m = medication(id);
        return m == null ? id : m.getName();
    }

    public List<Patient> patients() {
        return new ArrayList<>(patients.values());
    }

    public List<Doctor> doctors() {
        return new ArrayList<>(doctors.values());
    }

    public List<Appointment> appointments() {
        return new ArrayList<>(appointments.values());
    }

    public List<Medication> medications() {
        return new ArrayList<>(medications.values());
    }

    public List<Consultation> consultations() {
        return consultations;
    }

    public List<Prescription> prescriptions() {
        return prescriptions;
    }

    public List<Invoice> invoices() {
        return invoices;
    }

    public List<QueueEntry> queue() {
        return queue;
    }

    /** Patient of a consultation (through its appointment). */
    public Patient patientOfConsultation(Consultation c) {
        Appointment a = appointment(c.getAppointmentId());
        return a == null ? null : patient(a.getPatientId());
    }

    public Consultation consultation(String id) {
        for (Consultation c : consultations) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    public Consultation consultationOfAppointment(String appointmentId) {
        for (Consultation c : consultations) {
            if (c.getAppointmentId().equalsIgnoreCase(appointmentId)) {
                return c;
            }
        }
        return null;
    }

    public Invoice invoiceOfAppointment(String appointmentId) {
        for (Invoice i : invoices) {
            if (i.getAppointmentId().equalsIgnoreCase(appointmentId)) {
                return i;
            }
        }
        return null;
    }
}
