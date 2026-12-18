package service;

import java.time.LocalDate;
import java.util.ArrayList;

import model.Appointment;
import model.AppointmentStatus;
import model.Invoice;
import model.Medication;
import model.QueueEntry;
import model.QueueStatus;
import storage.FileHandler;

public class ReportService implements ReportAccess {

    @Override
    public int getPatientCount() {
        return FileHandler.loadPatients().size();
    }

    @Override
    public ArrayList<Appointment> getAppointmentsOn(LocalDate date) {
        ArrayList<Appointment> result = new ArrayList<>();

        if (date == null) {
            return result;
        }

        for (Appointment appointment : FileHandler.loadAppointments()) {
            if (appointment.getDateTime() != null
                    && appointment.getDateTime().toLocalDate().equals(date)) {
                result.add(appointment);
            }
        }

        return result;
    }

    @Override
    public ArrayList<Appointment> getAppointmentsForDoctorOn(
            String doctorId, LocalDate date) {
        ArrayList<Appointment> result = new ArrayList<>();

        if (doctorId == null || date == null) {
            return result;
        }

        for (Appointment appointment : getAppointmentsOn(date)) {
            if (appointment.getDoctorId().equalsIgnoreCase(doctorId.trim())) {
                result.add(appointment);
            }
        }

        return result;
    }

    @Override
    public int getAppointmentCountByStatus(AppointmentStatus status) {
        int count = 0;

        if (status == null) {
            return count;
        }

        for (Appointment appointment : FileHandler.loadAppointments()) {
            if (appointment.getStatus() == status) {
                count++;
            }
        }

        return count;
    }

    @Override
    public int getWaitingPatientCount() {
        int count = 0;

        for (QueueEntry entry : FileHandler.loadQueueEntries()) {
            if (entry.getStatus() == QueueStatus.WAITING) {
                count++;
            }
        }

        return count;
    }

    @Override
    public double getRevenueCollected() {
        double total = 0;

        for (Invoice invoice : FileHandler.loadInvoices()) {
            total += invoice.getAmountPaid();
        }

        return total;
    }

    @Override
    public ArrayList<Medication> getLowStockMedications() {
        ArrayList<Medication> lowStock = new ArrayList<>();

        for (Medication medication : FileHandler.loadMedications()) {
            if (medication.isLowStock()) {
                lowStock.add(medication);
            }
        }

        return lowStock;
    }
}