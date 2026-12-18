/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;

import java.time.LocalDate;

/**
 *
 * @author YEHIA
 */
public class Invoice implements Serializable {

    private static final long serialVersionUID = 1L;

    private String id;
    private String patientId;
    private String appointmentId;
    private double totalAmount;
    private double amountPaid;
    private LocalDate issueDate;
    private InvoiceStatus status;

    public Invoice(String id, String patientId, String appointmentId,
            double totalAmount, double amountPaid,
            LocalDate issueDate, InvoiceStatus status) {
        this.id = id;
        this.patientId = patientId;
        this.appointmentId = appointmentId;
        this.totalAmount = totalAmount;
        this.amountPaid = amountPaid;
        this.issueDate = issueDate;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public InvoiceStatus getStatus() {
        return status;
    }

    public double getRemainingBalance() {
        return totalAmount - amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public void setStatus(InvoiceStatus status) {
        this.status = status;
    }

}
