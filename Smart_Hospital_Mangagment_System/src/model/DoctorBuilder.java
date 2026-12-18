package model;

import java.time.LocalTime;

public class DoctorBuilder {

    private String id;
    private String name;
    private String department;
    private String specialty;
    private LocalTime workStart;
    private LocalTime workEnd;
    private int appointmentDurationMinutes;
    private double consultationFee;
    private boolean active = true;

    public DoctorBuilder id(String id) {
        this.id = id;
        return this;
    }

    public DoctorBuilder name(String name) {
        this.name = name;
        return this;
    }

    public DoctorBuilder department(String department) {
        this.department = department;
        return this;
    }

    public DoctorBuilder specialty(String specialty) {
        this.specialty = specialty;
        return this;
    }

    public DoctorBuilder workStart(LocalTime workStart) {
        this.workStart = workStart;
        return this;
    }

    public DoctorBuilder workEnd(LocalTime workEnd) {
        this.workEnd = workEnd;
        return this;
    }

    public DoctorBuilder appointmentDurationMinutes(int minutes) {
        this.appointmentDurationMinutes = minutes;
        return this;
    }

    public DoctorBuilder consultationFee(double fee) {
        this.consultationFee = fee;
        return this;
    }

    public DoctorBuilder active(boolean active) {
        this.active = active;
        return this;
    }

    public Doctor build() {
        if (isBlank(id) || isBlank(name) || isBlank(department)
                || isBlank(specialty)) {
            throw new IllegalStateException(
                    "Doctor ID, name, department, and specialty are required.");
        }

        if (workStart == null || workEnd == null
                || !workStart.isBefore(workEnd)) {
            throw new IllegalStateException("Doctor working hours are invalid.");
        }

        if (appointmentDurationMinutes <= 0) {
            throw new IllegalStateException(
                    "Appointment duration must be greater than zero.");
        }

        if (Double.isNaN(consultationFee)
                || Double.isInfinite(consultationFee)
                || consultationFee < 0) {
            throw new IllegalStateException("Consultation fee is invalid.");
        }

        return new Doctor(
                id.trim(),
                name.trim(),
                department.trim(),
                specialty.trim(),
                workStart,
                workEnd,
                appointmentDurationMinutes,
                consultationFee,
                active
        );
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
