package service;

import java.time.LocalDate;
import java.util.ArrayList;

import model.Appointment;
import model.AppointmentStatus;
import model.Medication;

public interface ReportAccess {
    int getPatientCount();

    ArrayList<Appointment> getAppointmentsOn(LocalDate date);

    ArrayList<Appointment> getAppointmentsForDoctorOn(
            String doctorId, LocalDate date);

    int getAppointmentCountByStatus(AppointmentStatus status);

    int getWaitingPatientCount();

    double getRevenueCollected();

    ArrayList<Medication> getLowStockMedications();
}