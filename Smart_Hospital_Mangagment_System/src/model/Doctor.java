/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.time.LocalTime;


/**
 *
 * @author YEHIA
 */
public class Doctor implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;
    private String name;
    private String department;
    private String specialty;
    private LocalTime workStart;
    private LocalTime workEnd;
    private int appointmentDurationMinutes;
    private double consultationFee;
    private boolean active;

    public Doctor(String id, String name, String department, String specialty, LocalTime workStart, LocalTime workEnd, int appointmentDurationMinutes, double consultationFee, boolean active) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.specialty = specialty;
        this.workStart = workStart;
        this.workEnd = workEnd;
        this.appointmentDurationMinutes = appointmentDurationMinutes;
        this.consultationFee = consultationFee;
        this.active = active;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getSpecialty() {
        return specialty;
    }

    public LocalTime getWorkStart() {
        return workStart;
    }

    public LocalTime getWorkEnd() {
        return workEnd;
    }

    public int getAppointmentDurationMinutes() {
        return appointmentDurationMinutes;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public boolean isActive() {
        return active;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public void setWorkStart(LocalTime workStart) {
        this.workStart = workStart;
    }

    public void setWorkEnd(LocalTime workEnd) {
        this.workEnd = workEnd;
    }

    public void setAppointmentDurationMinutes(int appointmentDurationMinutes) {
        this.appointmentDurationMinutes = appointmentDurationMinutes;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

}
