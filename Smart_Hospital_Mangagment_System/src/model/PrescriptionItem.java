package model;

import java.io.Serializable;

public class PrescriptionItem implements Serializable {

    private static final long serialVersionUID = 1L;

    private String medicationId;
    private String dosage;
    private String frequency;
    private int durationDays;
    private String instructions;
    private int quantityDispensed;

    public PrescriptionItem(String medicationId, String dosage, String frequency,
                            int durationDays, String instructions) {
        this.medicationId = medicationId;
        this.dosage = dosage;
        this.frequency = frequency;
        this.durationDays = durationDays;
        this.instructions = instructions;
        this.quantityDispensed = 0;
    }

    public String getMedicationId() {
        return medicationId;
    }

    public String getDosage() {
        return dosage;
    }

    public String getFrequency() {
        return frequency;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public String getInstructions() {
        return instructions;
    }

    public int getQuantityDispensed() {
        return quantityDispensed;
    }

    public void addQuantityDispensed(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Dispensed quantity must be greater than zero.");
        }

        quantityDispensed += quantity;
    }
}