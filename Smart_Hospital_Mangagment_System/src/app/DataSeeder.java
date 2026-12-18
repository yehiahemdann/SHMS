package app;

import java.time.LocalTime;
import model.UserRole;
import service.AuthenticationService;
import service.DoctorService;
import service.PharmacyService;

/**
 * Creates the first accounts and some starting data the first time the program runs
 * (only for files that are still empty), so every role can sign in.
 */
public final class DataSeeder {

    private DataSeeder() {
    }

    public static void seedIfEmpty() {
        AuthenticationService auth = new AuthenticationService();
        if (auth.getAllUsers().isEmpty()) {
            auth.addUser("admin", "admin123", UserRole.ADMINISTRATOR);
            auth.addUser("reception", "reception123", UserRole.RECEPTIONIST);
            auth.addUser("doctor", "doctor123", UserRole.DOCTOR);
            auth.addUser("pharmacist", "pharma123", UserRole.PHARMACIST);
            auth.addUser("accountant", "account123", UserRole.ACCOUNTANT);
        }
        DoctorService doctors = new DoctorService();
        if (doctors.getAllDepartments().isEmpty()) {
            String[] names = {"Cardiology", "Pediatrics", "Dermatology", "Neurology",
                "Orthopedics", "General Medicine", "Dentistry"};
            for (String name : names) {
                doctors.addDepartment(name);
            }
        }
        if (doctors.getAllDoctors().isEmpty()) {
            doctors.addDoctor("Mona Hassan", "Cardiology", "Interventional cardiology",
                    LocalTime.of(9, 0), LocalTime.of(15, 0), 30, 450);
            doctors.addDoctor("Karim Adel", "Pediatrics", "Child health",
                    LocalTime.of(10, 0), LocalTime.of(16, 0), 20, 300);
            doctors.addDoctor("Sara Nabil", "General Medicine", "Family medicine",
                    LocalTime.of(8, 0), LocalTime.of(14, 0), 15, 200);
        }
        PharmacyService pharmacy = new PharmacyService();
        if (pharmacy.getAllMedications().isEmpty()) {
            pharmacy.addMedication("Paracetamol 500mg", 240, 50);
            pharmacy.addMedication("Amoxicillin 500mg", 80, 30);
            pharmacy.addMedication("Ibuprofen 400mg", 25, 40);
            pharmacy.addMedication("Omeprazole 20mg", 60, 20);
            pharmacy.addMedication("Salbutamol inhaler", 12, 10);
        }
    }
}
