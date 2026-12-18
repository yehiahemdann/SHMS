/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;

import java.time.LocalDateTime;

/**
 *
 * @author YEHIA
 */
public class Consultation implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;
    private String appointmentId;
    private String symptoms;
    private String vitalSigns;
    private String diagnosis;
    private String notes;
    private LocalDateTime dateTime;

    public Consultation(String id, String appointmentId, String symptoms,
            String vitalSigns, String diagnosis, String notes,
            LocalDateTime dateTime) {
        
        this.id = id;
        this.appointmentId = appointmentId;
        this.symptoms = symptoms;
        this.vitalSigns = vitalSigns;
        this.diagnosis = diagnosis;
        this.notes = notes;
        this.dateTime = dateTime;
    }

    public String getId() {
        return id;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public String getVitalSigns() {
        return vitalSigns;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public String getNotes() {
        return notes;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    public void setVitalSigns(String vitalSigns) {
        this.vitalSigns = vitalSigns;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
