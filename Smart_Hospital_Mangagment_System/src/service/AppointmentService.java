package service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

import model.Appointment;
import model.AppointmentStatus;
import model.Doctor;
import model.Patient;
import storage.FileHandler;
import util.IdGenerator;

public class AppointmentService {

    private final ArrayList<Appointment> appointments;

    public AppointmentService() {
        appointments = FileHandler.loadAppointments();
    }

    public ArrayList<Appointment> getAllAppointments() {
        return new ArrayList<>(appointments);
    }

    public Appointment findAppointmentById(String appointmentId) {
        if (appointmentId == null || appointmentId.trim().isEmpty()) {
            return null;
        }

        for (Appointment appointment : appointments) {
            if (appointment.getId().equalsIgnoreCase(appointmentId.trim())) {
                return appointment;
            }
        }

        return null;
    }

    public Appointment bookAppointment(String patientId, String doctorId,
                                       LocalDateTime dateTime) {
        Patient patient = findPatient(patientId);
        if (patient == null) {
            throw new IllegalArgumentException("Patient was not found.");
        }

        Doctor doctor = findDoctor(doctorId);
        if (doctor == null || !doctor.isActive()) {
            throw new IllegalArgumentException(
                    "Doctor was not found or is inactive.");
        }

        validateAppointmentTime(doctor, dateTime);

        if (!isDoctorAvailable(doctor, dateTime, null)) {
            throw new IllegalArgumentException(
                    "The doctor already has an appointment at that time.");
        }

        Appointment appointment = new Appointment(
                IdGenerator.generateId("APT"),
                patientId,
                doctorId,
                dateTime,
                AppointmentStatus.BOOKED
        );

        appointments.add(appointment);
        FileHandler.saveAppointments(appointments);

        return appointment;
    }

    public boolean rescheduleAppointment(String appointmentId,
                                         LocalDateTime newDateTime) {
        Appointment appointment = findAppointmentById(appointmentId);

        if (appointment == null
                || appointment.getStatus() != AppointmentStatus.BOOKED) {
            return false;
        }

        Doctor doctor = findDoctor(appointment.getDoctorId());
        if (doctor == null || !doctor.isActive()) {
            return false;
        }

        validateAppointmentTime(doctor, newDateTime);

        if (!isDoctorAvailable(doctor, newDateTime, appointment.getId())) {
            throw new IllegalArgumentException(
                    "The doctor already has an appointment at that time.");
        }

        appointment.setDateTime(newDateTime);
        FileHandler.saveAppointments(appointments);

        return true;
    }

    public boolean cancelAppointment(String appointmentId) {
        Appointment appointment = findAppointmentById(appointmentId);

        if (appointment == null
                || appointment.getStatus() != AppointmentStatus.BOOKED) {
            return false;
        }

        appointment.setStatus(AppointmentStatus.CANCELLED);
        FileHandler.saveAppointments(appointments);

        return true;
    }

    public boolean changeAppointmentStatus(String appointmentId,
                                           AppointmentStatus newStatus) {
        Appointment appointment = findAppointmentById(appointmentId);

        if (appointment == null || newStatus == null) {
            return false;
        }

        if (!isAllowedStatusChange(appointment.getStatus(), newStatus)) {
            return false;
        }

        appointment.setStatus(newStatus);
        FileHandler.saveAppointments(appointments);

        return true;
    }

    private Patient findPatient(String patientId) {
        if (patientId == null) {
            return null;
        }

        for (Patient patient : FileHandler.loadPatients()) {
            if (patient.getId().equalsIgnoreCase(patientId.trim())) {
                return patient;
            }
        }

        return null;
    }

    private Doctor findDoctor(String doctorId) {
        if (doctorId == null) {
            return null;
        }

        for (Doctor doctor : FileHandler.loadDoctors()) {
            if (doctor.getId().equalsIgnoreCase(doctorId.trim())) {
                return doctor;
            }
        }

        return null;
    }

    private void validateAppointmentTime(Doctor doctor,
                                         LocalDateTime dateTime) {
        if (dateTime == null) {
            throw new IllegalArgumentException("Appointment date and time are required.");
        }

        int duration = doctor.getAppointmentDurationMinutes();
        if (duration <= 0) {
            throw new IllegalArgumentException(
                    "Doctor's appointment duration must be greater than zero.");
        }

        LocalTime startTime = dateTime.toLocalTime();
        LocalTime endTime = startTime.plusMinutes(duration);

        if (startTime.isBefore(doctor.getWorkStart())
                || !endTime.isAfter(startTime)
                || endTime.isAfter(doctor.getWorkEnd())) {
            throw new IllegalArgumentException(
                    "Appointment must fit within the doctor's working hours.");
        }
    }

    private boolean isDoctorAvailable(Doctor doctor,
                                      LocalDateTime newDateTime,
                                      String appointmentToIgnore) {
        LocalDateTime newEnd = newDateTime.plusMinutes(
                doctor.getAppointmentDurationMinutes());

        for (Appointment existing : appointments) {
            if (!existing.getDoctorId().equalsIgnoreCase(doctor.getId())) {
                continue;
            }

            if (appointmentToIgnore != null
                    && existing.getId().equalsIgnoreCase(appointmentToIgnore)) {
                continue;
            }

            AppointmentStatus status = existing.getStatus();
            if (status == AppointmentStatus.CANCELLED
                    || status == AppointmentStatus.NO_SHOW) {
                continue;
            }

            LocalDateTime existingStart = existing.getDateTime();
            LocalDateTime existingEnd = existingStart.plusMinutes(
                    doctor.getAppointmentDurationMinutes());

            boolean overlaps = newDateTime.isBefore(existingEnd)
                    && existingStart.isBefore(newEnd);

            if (overlaps) {
                return false;
            }
        }

        return true;
    }

    private boolean isAllowedStatusChange(AppointmentStatus current,
                                          AppointmentStatus next) {
        if (current == next) {
            return true;
        }

        switch (current) {
            case BOOKED:
                return next == AppointmentStatus.CHECKED_IN
                        || next == AppointmentStatus.CANCELLED
                        || next == AppointmentStatus.NO_SHOW;

            case CHECKED_IN:
                return next == AppointmentStatus.IN_PROGRESS
                        || next == AppointmentStatus.CANCELLED;

            case IN_PROGRESS:
                return next == AppointmentStatus.COMPLETED;

            default:
                return false;
        }
    }

    /**
     * Free start times for a doctor on a date, one per appointment slot.
     * Used by the booking screen to show only times that can be booked.
     * appointmentToIgnore lets a rescheduled appointment keep its own slot.
     */
    public List<LocalTime> getAvailableSlots(String doctorId, LocalDate date,
                                            String appointmentToIgnore) {
        List<LocalTime> slots = new ArrayList<>();
        Doctor doctor = findDoctor(doctorId);
        if (doctor == null || !doctor.isActive() || date == null
                || doctor.getAppointmentDurationMinutes() <= 0) {
            return slots;
        }
        LocalTime time = doctor.getWorkStart();
        int duration = doctor.getAppointmentDurationMinutes();
        while (!time.plusMinutes(duration).isAfter(doctor.getWorkEnd())
                && time.plusMinutes(duration).isAfter(time)) {
            if (isDoctorAvailable(doctor, date.atTime(time), appointmentToIgnore)) {
                slots.add(time);
            }
            time = time.plusMinutes(duration);
        }
        return slots;
    }
}
