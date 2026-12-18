package service;

import java.time.LocalDate;
import java.util.ArrayList;

import model.Appointment;
import model.Invoice;
import model.InvoiceStatus;
import model.Patient;
import storage.FileHandler;
import util.IdGenerator;

public class BillingService {
    private final ArrayList<Invoice> invoices;

    public BillingService() {
        invoices = FileHandler.loadInvoices();
    }

    public ArrayList<Invoice> getAllInvoices() {
        return new ArrayList<>(invoices);
    }

    public Invoice createInvoice(String patientId, String appointmentId,
                                 double totalAmount) {
        if (Double.isNaN(totalAmount) || Double.isInfinite(totalAmount)
                || totalAmount < 0)
            throw new IllegalArgumentException("Invoice amount must be valid and non-negative.");

        Patient patient = findPatient(patientId);
        if (patient == null)
            throw new IllegalArgumentException("Patient was not found.");
        Appointment appointment = findAppointment(appointmentId);
        if (appointment == null)
            throw new IllegalArgumentException("Appointment was not found.");
        if (!appointment.getPatientId().equalsIgnoreCase(patientId))
            throw new IllegalArgumentException(
                    "The appointment does not belong to this patient.");

        Invoice invoice = new Invoice(IdGenerator.generateId("INV"), patientId,
                appointmentId, totalAmount, 0.0, LocalDate.now(),
                totalAmount == 0 ? InvoiceStatus.PAID : InvoiceStatus.UNPAID);
        invoices.add(invoice);
        FileHandler.saveInvoices(invoices);
        return invoice;
    }

    public Invoice findInvoiceById(String id) {
        if (id == null) return null;
        for (Invoice invoice : invoices)
            if (invoice.getId().equalsIgnoreCase(id.trim())) return invoice;
        return null;
    }

    public boolean recordPayment(String invoiceId, double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0)
            throw new IllegalArgumentException("Payment must be a valid positive amount.");
        Invoice invoice = findInvoiceById(invoiceId);
        if (invoice == null) return false;
        if (amount > invoice.getRemainingBalance())
            throw new IllegalArgumentException(
                    "Payment cannot exceed the remaining balance.");

        double paid = invoice.getAmountPaid() + amount;
        invoice.setAmountPaid(paid);
        invoice.setStatus(paid >= invoice.getTotalAmount()
                ? InvoiceStatus.PAID : InvoiceStatus.PARTIALLY_PAID);
        FileHandler.saveInvoices(invoices);
        return true;
    }

    private Patient findPatient(String id) {
        if (id == null) return null;
        for (Patient patient : FileHandler.loadPatients())
            if (patient.getId().equalsIgnoreCase(id.trim())) return patient;
        return null;
    }

    private Appointment findAppointment(String id) {
        if (id == null) return null;
        for (Appointment appointment : FileHandler.loadAppointments())
            if (appointment.getId().equalsIgnoreCase(id.trim())) return appointment;
        return null;
    }

    /**
     * Invoice total = (consultation fee + extra services + medication charges)
     * minus a percentage discount. Used before createInvoice.
     */
    public double calculateTotal(double consultationFee, double extraCharges,
                                 double medicationCharges, double discountPercent) {
        if (consultationFee < 0 || extraCharges < 0 || medicationCharges < 0)
            throw new IllegalArgumentException("Charges cannot be negative.");
        if (discountPercent < 0 || discountPercent > 100)
            throw new IllegalArgumentException("Discount must be between 0 and 100 percent.");
        double subtotal = consultationFee + extraCharges + medicationCharges;
        return Math.round(subtotal * (100 - discountPercent)) / 100.0;
    }
}
