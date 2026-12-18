package storage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;

import model.Appointment;
import model.Consultation;
import model.Department;
import model.Doctor;
import model.Invoice;
import model.Medication;
import model.Patient;
import model.Prescription;
import model.QueueEntry;
import model.User;

public class FileHandler {

    private static final String DATA_FOLDER = "data";

    public static void savePatients(ArrayList<Patient> patients) {
        saveList(patients, "patients.dat", "patients");
    }

    public static ArrayList<Patient> loadPatients() {
        return loadList("patients.dat", "patients");
    }

    public static void saveDoctors(ArrayList<Doctor> doctors) {
        saveList(doctors, "doctors.dat", "doctors");
    }

    public static ArrayList<Doctor> loadDoctors() {
        return loadList("doctors.dat", "doctors");
    }

    public static void saveDepartments(ArrayList<Department> departments) {
        saveList(departments, "departments.dat", "departments");
    }

    public static ArrayList<Department> loadDepartments() {
        return loadList("departments.dat", "departments");
    }

    public static void saveAppointments(ArrayList<Appointment> appointments) {
        saveList(appointments, "appointments.dat", "appointments");
    }

    public static ArrayList<Appointment> loadAppointments() {
        return loadList("appointments.dat", "appointments");
    }

    public static void saveConsultations(ArrayList<Consultation> consultations) {
        saveList(consultations, "consultations.dat", "consultations");
    }

    public static ArrayList<Consultation> loadConsultations() {
        return loadList("consultations.dat", "consultations");
    }

    public static void savePrescriptions(ArrayList<Prescription> prescriptions) {
        saveList(prescriptions, "prescriptions.dat", "prescriptions");
    }

    public static ArrayList<Prescription> loadPrescriptions() {
        return loadList("prescriptions.dat", "prescriptions");
    }

    public static void saveMedications(ArrayList<Medication> medications) {
        saveList(medications, "medications.dat", "medications");
    }

    public static ArrayList<Medication> loadMedications() {
        return loadList("medications.dat", "medications");
    }

    public static void saveInvoices(ArrayList<Invoice> invoices) {
        saveList(invoices, "invoices.dat", "invoices");
    }

    public static ArrayList<Invoice> loadInvoices() {
        return loadList("invoices.dat", "invoices");
    }

    public static void saveQueueEntries(ArrayList<QueueEntry> queueEntries) {
        saveList(queueEntries, "queueEntries.dat", "queue entries");
    }

    public static ArrayList<QueueEntry> loadQueueEntries() {
        return loadList("queueEntries.dat", "queue entries");
    }

    public static void saveUsers(ArrayList<User> users) {
        saveList(users, "users.dat", "users");
    }

    public static ArrayList<User> loadUsers() {
        return loadList("users.dat", "users");
    }

    private static <T extends Serializable> void saveList(
            ArrayList<T> list, String fileName, String dataType) {
        File file = new File(DATA_FOLDER, fileName);
        File folder = file.getParentFile();

        try {
            if (folder != null && !folder.exists() && !folder.mkdirs()) {
                throw new IOException("Could not create data folder: " + folder);
            }

            try (ObjectOutputStream output = new ObjectOutputStream(
                    new FileOutputStream(file))) {
                output.writeObject(list);
            }
        } catch (IOException e) {
            System.out.println("Error saving " + dataType + ": " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static <T> ArrayList<T> loadList(String fileName, String dataType) {
        File file = new File(DATA_FOLDER, fileName);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(file))) {
            Object savedObject = input.readObject();
            return (ArrayList<T>) savedObject;
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            System.out.println("Error loading " + dataType + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
