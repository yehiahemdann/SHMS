/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author YEHIA
 */
public class PrescriptionItem {

    private String medicationId;
    private String dosage;
    private String frequency;
    private int durationDays;
    private String instructions;

    public PrescriptionItem(String medicationId, String dosage, String frequency,
            int durationDays, String instructions) {
        this.medicationId = medicationId;
        this.dosage = dosage;
        this.frequency = frequency;
        this.durationDays = durationDays;
        this.instructions = instructions;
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

}
