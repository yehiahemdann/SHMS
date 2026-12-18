package service;

import java.time.LocalTime;
import java.util.ArrayList;

import model.Department;
import model.Doctor;
import model.DoctorBuilder;
import storage.FileHandler;
import util.IdGenerator;

public class DoctorService {

    private final ArrayList<Doctor> doctors;
    private final ArrayList<Department> departments;

    public DoctorService() {
        doctors = FileHandler.loadDoctors();
        departments = FileHandler.loadDepartments();
    }

    public ArrayList<Doctor> getAllDoctors() {
        return new ArrayList<>(doctors);
    }

    public ArrayList<Department> getAllDepartments() {
        return new ArrayList<>(departments);
    }

    public Department addDepartment(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Department name is required.");
        }

        String cleanName = name.trim();

        if (findDepartmentByName(cleanName) != null) {
            throw new IllegalArgumentException(
                    "That department already exists.");
        }

        Department department = new Department(
                IdGenerator.generateId("DEP"),
                cleanName
        );

        departments.add(department);
        FileHandler.saveDepartments(departments);

        return department;
    }

    public boolean renameDepartment(String id, String newName) {
        if (newName == null || newName.trim().isEmpty()) {
            throw new IllegalArgumentException("Department name is required.");
        }

        Department department = findDepartmentById(id);

        if (department == null) {
            return false;
        }

        String cleanName = newName.trim();
        Department duplicate = findDepartmentByName(cleanName);

        if (duplicate != null
                && !duplicate.getId().equalsIgnoreCase(id)) {
            throw new IllegalArgumentException(
                    "That department name is already in use.");
        }

        String oldName = department.getName();
        department.setName(cleanName);

        for (Doctor doctor : doctors) {
            if (doctor.getDepartment() != null
                    && doctor.getDepartment().equalsIgnoreCase(oldName)) {
                doctor.setDepartment(cleanName);
            }
        }

        FileHandler.saveDepartments(departments);
        FileHandler.saveDoctors(doctors);

        return true;
    }

    public Doctor addDoctor(String name, String departmentName,
            String specialty, LocalTime workStart,
            LocalTime workEnd, int durationMinutes,
            double consultationFee) {
        validateDoctor(name, departmentName, specialty, workStart, workEnd,
                durationMinutes, consultationFee);

        Doctor doctor = new DoctorBuilder()
                .id(IdGenerator.generateId("DOC"))
                .name(name)
                .department(departmentName)
                .specialty(specialty)
                .workStart(workStart)
                .workEnd(workEnd)
                .appointmentDurationMinutes(durationMinutes)
                .consultationFee(consultationFee)
                .build();

        doctors.add(doctor);
        FileHandler.saveDoctors(doctors);

        return doctor;
    }

    public Doctor findDoctorById(String id) {
        if (id == null || id.trim().isEmpty()) {
            return null;
        }

        for (Doctor doctor : doctors) {
            if (doctor.getId().equalsIgnoreCase(id.trim())) {
                return doctor;
            }
        }

        return null;
    }

    public Department findDepartmentById(String id) {
        if (id == null || id.trim().isEmpty()) {
            return null;
        }

        for (Department department : departments) {
            if (department.getId().equalsIgnoreCase(id.trim())) {
                return department;
            }
        }

        return null;
    }

    public boolean updateDoctor(String id, String name,
            String departmentName, String specialty,
            LocalTime workStart, LocalTime workEnd,
            int durationMinutes, double consultationFee) {
        validateDoctor(name, departmentName, specialty, workStart, workEnd,
                durationMinutes, consultationFee);

        Doctor doctor = findDoctorById(id);

        if (doctor == null) {
            return false;
        }

        doctor.setName(name.trim());
        doctor.setDepartment(departmentName.trim());
        doctor.setSpecialty(specialty.trim());
        doctor.setWorkStart(workStart);
        doctor.setWorkEnd(workEnd);
        doctor.setAppointmentDurationMinutes(durationMinutes);
        doctor.setConsultationFee(consultationFee);

        FileHandler.saveDoctors(doctors);

        return true;
    }

    public boolean deactivateDoctor(String id) {
        Doctor doctor = findDoctorById(id);

        if (doctor == null) {
            return false;
        }

        doctor.setActive(false);
        FileHandler.saveDoctors(doctors);

        return true;
    }

    private Department findDepartmentByName(String name) {
        for (Department department : departments) {
            if (department.getName().equalsIgnoreCase(name)) {
                return department;
            }
        }

        return null;
    }

    private void validateDoctor(String name, String department,
            String specialty, LocalTime start,
            LocalTime end, int duration, double fee) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Doctor name is required.");
        }

        if (department == null || department.trim().isEmpty()
                || findDepartmentByName(department.trim()) == null) {
            throw new IllegalArgumentException(
                    "Create or select a valid department first.");
        }

        if (specialty == null || specialty.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Doctor specialty is required.");
        }

        if (start == null || end == null || !start.isBefore(end)) {
            throw new IllegalArgumentException("Working hours are invalid.");
        }

        if (duration <= 0) {
            throw new IllegalArgumentException(
                    "Appointment duration must be positive.");
        }

        if (Double.isNaN(fee) || Double.isInfinite(fee) || fee < 0) {
            throw new IllegalArgumentException(
                    "Consultation fee must be valid and non-negative.");
        }
    }
}
