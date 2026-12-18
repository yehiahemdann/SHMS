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
public class QueueEntry implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;
    private String appointmentId;
    private int tokenNumber;
    private QueueStatus status;
    private boolean priority;
    private LocalDateTime checkInTime;

    public QueueEntry(String id, String appointmentId, int tokenNumber,
            QueueStatus status, boolean priority,
            LocalDateTime checkInTime) {
        this.id = id;
        this.appointmentId = appointmentId;
        this.tokenNumber = tokenNumber;
        this.status = status;
        this.priority = priority;
        this.checkInTime = checkInTime;
    }

    public String getId() {
        return id;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public int getTokenNumber() {
        return tokenNumber;
    }

    public QueueStatus getStatus() {
        return status;
    }

    public boolean isPriority() {
        return priority;
    }

    public LocalDateTime getCheckInTime() {
        return checkInTime;
    }

    public void setStatus(QueueStatus status) {
        this.status = status;
    }

    public void setPriority(boolean priority) {
        this.priority = priority;
    }

}
