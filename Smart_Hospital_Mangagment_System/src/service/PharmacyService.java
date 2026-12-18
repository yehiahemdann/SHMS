package service;

import java.util.ArrayList;
import model.Consultation;
import java.util.List;

import model.Medication;
import model.Prescription;
import model.PrescriptionItem;
import storage.FileHandler;
import util.IdGenerator;

public class PharmacyService {
    private final ArrayList<Medication> medications;
    private final ArrayList<Prescription> prescriptions;

    public PharmacyService() {
        medications = FileHandler.loadMedications();
        prescriptions = FileHandler.loadPrescriptions();
    }

    public ArrayList<Medication> getAllMedications() {
        return new ArrayList<>(medications);
    }

    public ArrayList<Prescription> getAllPrescriptions() {
        return new ArrayList<>(prescriptions);
    }

    public Medication addMedication(String name, int startingStock,
                                    int reorderThreshold) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Medication name is required.");
        if (startingStock < 0 || reorderThreshold < 0)
            throw new IllegalArgumentException("Stock values cannot be negative.");

        Medication medication = new Medication(IdGenerator.generateId("MED"),
                name.trim(), startingStock, reorderThreshold);
        medications.add(medication);
        FileHandler.saveMedications(medications);
        return medication;
    }

    public Medication findMedicationById(String id) {
        if (id == null) return null;
        for (Medication medication : medications)
            if (medication.getId().equalsIgnoreCase(id.trim())) return medication;
        return null;
    }

    public boolean addStock(String medicationId, int quantity) {
        if (quantity <= 0)
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        Medication medication = findMedicationById(medicationId);
        if (medication == null) return false;
        medication.setQuantityInStock(medication.getQuantityInStock() + quantity);
        FileHandler.saveMedications(medications);
        return true;
    }

    public boolean dispenseMedication(String prescriptionId,
                                      String medicationId, int quantity) {
        if (quantity <= 0)
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        Prescription prescription = findPrescriptionById(prescriptionId);
        if (prescription == null)
            throw new IllegalArgumentException("Prescription was not found.");

        PrescriptionItem prescribedItem = null;
        for (PrescriptionItem item : prescription.getItems()) {
            if (item.getMedicationId().equalsIgnoreCase(medicationId)) {
                prescribedItem = item;
                break;
            }
        }
        if (prescribedItem == null)
            throw new IllegalArgumentException(
                    "This medication is not listed on the prescription.");

        Medication medication = findMedicationById(medicationId);
        if (medication == null)
            throw new IllegalArgumentException("Medication was not found.");
        if (medication.getQuantityInStock() < quantity)
            throw new IllegalArgumentException("There is not enough stock.");

        medication.setQuantityInStock(medication.getQuantityInStock() - quantity);
        prescribedItem.addQuantityDispensed(quantity);
        FileHandler.saveMedications(medications);
        FileHandler.savePrescriptions(prescriptions);
        return true;
    }

    private Prescription findPrescriptionById(String id) {
        if (id == null) return null;
        for (Prescription prescription : prescriptions)
            if (prescription.getId().equalsIgnoreCase(id.trim())) return prescription;
        return null;
    }

    /**
     * Creates a prescription for a recorded consultation with at least one item.
     * Each item must name a known medication and have a dosage, frequency and duration.
     */
    public Prescription createPrescription(String consultationId,
                                           List<PrescriptionItem> items) {
        if (items == null || items.isEmpty())
            throw new IllegalArgumentException("Add at least one medication to the prescription.");
        boolean consultationExists = false;
        for (Consultation consultation : FileHandler.loadConsultations())
            if (consultation.getId().equalsIgnoreCase(consultationId)) consultationExists = true;
        if (!consultationExists)
            throw new IllegalArgumentException("Consultation was not found.");
        for (PrescriptionItem item : items) {
            if (findMedicationById(item.getMedicationId()) == null)
                throw new IllegalArgumentException("Medication was not found.");
            if (item.getDosage() == null || item.getDosage().trim().isEmpty()
                    || item.getFrequency() == null || item.getFrequency().trim().isEmpty())
                throw new IllegalArgumentException("Dosage and frequency are required.");
            if (item.getDurationDays() <= 0)
                throw new IllegalArgumentException("Duration must be at least one day.");
        }
        Prescription prescription = new Prescription(
                IdGenerator.generateId("PRE"), consultationId);
        for (PrescriptionItem item : items) prescription.addItem(item);
        prescriptions.add(prescription);
        FileHandler.savePrescriptions(prescriptions);
        return prescription;
    }
}
