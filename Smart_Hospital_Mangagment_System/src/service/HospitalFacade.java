package service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

import model.Appointment;
import model.Consultation;
import model.Patient;
import model.QueueEntry;
import model.Medication;

public class HospitalFacade {

    private final PatientService patientService;
    private final AppointmentService appointmentService;
    private final QueueService queueService;
    private final ConsultationService consultationService;
    private final ReportService reportService;

    public HospitalFacade() {
        patientService = new PatientService();
        appointmentService = new AppointmentService();
        queueService = new QueueService();
        consultationService = new ConsultationService();
        reportService = new ReportService();
    }

    public Patient registerPatient(String name, String phone, String address,
            LocalDate dateOfBirth,
            String emergencyContact) {
        return patientService.registerPatient(
                name, phone, address, dateOfBirth, emergencyContact);
    }

    public Appointment bookAppointment(String patientId, String doctorId,
            LocalDateTime dateTime) {
        return appointmentService.bookAppointment(
                patientId, doctorId, dateTime);
    }

    public QueueEntry checkInPatient(String appointmentId, boolean priority) {
        return queueService.checkIn(appointmentId, priority);
    }

    public QueueEntry callNextPatient() {
        return queueService.callNext();
    }

    public boolean startConsultation(String queueEntryId) {
        return queueService.startConsultation(queueEntryId);
    }

    public Consultation recordConsultation(String appointmentId,
            String symptoms,
            String vitalSigns,
            String diagnosis,
            String notes) {
        return consultationService.recordConsultation(
                appointmentId, symptoms, vitalSigns, diagnosis, notes);
    }

    public boolean finishConsultation(String queueEntryId) {
        return queueService.completeQueueEntry(queueEntryId);
    }

    public ArrayList<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    public ArrayList<Appointment> getAppointmentsOn(LocalDate date) {
        return reportService.getAppointmentsOn(date);
    }

    public int getWaitingPatientCount() {
        return reportService.getWaitingPatientCount();
    }

    public double getRevenueCollected() {
        return reportService.getRevenueCollected();
    }

    public ArrayList<Medication> getLowStockMedications() {
        return reportService.getLowStockMedications();
    }
}
