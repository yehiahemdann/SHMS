package service;

import java.time.LocalDate;
import java.util.ArrayList;

import model.Appointment;
import model.AppointmentStatus;
import model.Medication;
import model.User;
import model.UserRole;

public class ReportServiceProxy implements ReportAccess {

    private final ReportAccess reportService;
    private final User user;

    public ReportServiceProxy(User user) {
        this.user = user;
        this.reportService = new ReportService();
    }

    @Override
    public int getPatientCount() {
        checkAccess(UserRole.ADMINISTRATOR, UserRole.RECEPTIONIST);
        return reportService.getPatientCount();
    }

    @Override
    public ArrayList<Appointment> getAppointmentsOn(LocalDate date) {
        checkAccess(UserRole.ADMINISTRATOR, UserRole.RECEPTIONIST,
                UserRole.DOCTOR);
        return reportService.getAppointmentsOn(date);
    }

    @Override
    public ArrayList<Appointment> getAppointmentsForDoctorOn(
            String doctorId, LocalDate date) {
        checkAccess(UserRole.ADMINISTRATOR, UserRole.RECEPTIONIST,
                UserRole.DOCTOR);
        return reportService.getAppointmentsForDoctorOn(doctorId, date);
    }

    @Override
    public int getAppointmentCountByStatus(AppointmentStatus status) {
        checkAccess(UserRole.ADMINISTRATOR, UserRole.RECEPTIONIST,
                UserRole.DOCTOR);
        return reportService.getAppointmentCountByStatus(status);
    }

    @Override
    public int getWaitingPatientCount() {
        checkAccess(UserRole.ADMINISTRATOR, UserRole.RECEPTIONIST,
                UserRole.DOCTOR);
        return reportService.getWaitingPatientCount();
    }

    @Override
    public double getRevenueCollected() {
        checkAccess(UserRole.ADMINISTRATOR, UserRole.ACCOUNTANT);
        return reportService.getRevenueCollected();
    }

    @Override
    public ArrayList<Medication> getLowStockMedications() {
        checkAccess(UserRole.ADMINISTRATOR, UserRole.PHARMACIST);
        return reportService.getLowStockMedications();
    }

    private void checkAccess(UserRole... allowedRoles) {
        if (user == null || user.getRole() == null) {
            throw new SecurityException("You must be logged in to view reports.");
        }

        for (UserRole allowedRole : allowedRoles) {
            if (user.getRole() == allowedRole) {
                return;
            }
        }

        throw new SecurityException(
                "Your role does not have permission to view this report.");
    }
}