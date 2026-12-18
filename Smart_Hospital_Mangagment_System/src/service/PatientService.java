package service;

import java.time.LocalDate;
import java.util.ArrayList;

import model.Patient;
import storage.FileHandler;
import util.IdGenerator;

public class PatientService {

    private final ArrayList<Patient> patients;

    public PatientService() {
        // Load saved patients when the service is created.
        patients = FileHandler.loadPatients();
    }

    public ArrayList<Patient> getAllPatients() {
        return new ArrayList<>(patients);
    }

    public Patient registerPatient(String name, String phone, String address,
                                   LocalDate dateOfBirth, String emergencyContact) {
        validatePatientDetails(name, phone);

        Patient patient = new Patient(
                IdGenerator.generateId("PAT"),
                name.trim(),
                phone.trim(),
                address == null ? "" : address.trim(),
                dateOfBirth,
                emergencyContact == null ? "" : emergencyContact.trim()
        );

        patients.add(patient);
        FileHandler.savePatients(patients);

        return patient;
    }

    public Patient findPatientById(String id) {
        if (id == null || id.isBlank()) {
            return null;
        }

        for (Patient patient : patients) {
            if (patient.getId().equalsIgnoreCase(id.trim())) {
                return patient;
            }
        }

        return null;
    }

    public ArrayList<Patient> searchPatientsByName(String searchText) {
        ArrayList<Patient> matches = new ArrayList<>();

        if (searchText == null || searchText.isBlank()) {
            return matches;
        }

        String search = searchText.trim().toLowerCase();

        for (Patient patient : patients) {
            if (patient.getName().toLowerCase().contains(search)) {
                matches.add(patient);
            }
        }

        return matches;
    }

    public boolean updatePatient(String id, String name, String phone,
                                 String address, LocalDate dateOfBirth,
                                 String emergencyContact) {
        validatePatientDetails(name, phone);

        Patient patient = findPatientById(id);

        if (patient == null) {
            return false;
        }

        patient.setName(name.trim());
        patient.setPhone(phone.trim());
        patient.setAddress(address == null ? "" : address.trim());
        patient.setDateOfBirth(dateOfBirth);
        patient.setEmergencyContact(
                emergencyContact == null ? "" : emergencyContact.trim()
        );

        FileHandler.savePatients(patients);
        return true;
    }

    private void validatePatientDetails(String name, String phone) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Patient name is required.");
        }

        if (phone == null || phone.isBlank()) {
            throw new IllegalArgumentException("Patient phone is required.");
        }
    }
}