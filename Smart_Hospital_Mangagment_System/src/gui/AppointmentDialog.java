/*
 * Smart Hospital Management System - Programming II, Fall 2026
 * GUI form: open in NetBeans and use the Design tab to drag and drop components.
 */
package gui;

import gui.support.Formats;
import gui.support.Services;
import gui.support.Theme;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import model.Appointment;
import model.Department;
import model.Doctor;
import model.Patient;
import service.AppointmentService;

/**
 * Books a new appointment, or reschedules an existing one (patient and doctor locked).
 * Only free slots inside the doctor's working hours are offered.
 */
public class AppointmentDialog extends javax.swing.JDialog {

    private final Appointment existing;
    private final List<Patient> patients = new ArrayList<>();
    private final List<Doctor> allDoctors = new ArrayList<>();
    private final List<Doctor> shownDoctors = new ArrayList<>();
    private final List<LocalTime> slots = new ArrayList<>();
    private Appointment result;
    private boolean loading;

    public AppointmentDialog(java.awt.Frame parent, Appointment existing, LocalDate day) {
        super(parent, true);
        this.existing = existing;
        initComponents();
        Theme.apply(getContentPane());
        loading = true;
        cmbPatient.removeAllItems();
        for (Patient p : Services.patients().getAllPatients()) {
            patients.add(p);
            cmbPatient.addItem(p.getName() + "   (" + p.getId() + ", " + p.getPhone() + ")");
        }
        cmbDepartment.removeAllItems();
        cmbDepartment.addItem("All departments");
        for (Department d : Services.doctors().getAllDepartments()) {
            cmbDepartment.addItem(d.getName());
        }
        for (Doctor d : Services.doctors().getAllDoctors()) {
            if (d.isActive() || (existing != null && d.getId().equals(existing.getDoctorId()))) {
                allDoctors.add(d);
            }
        }
        txtDay.setText(Formats.date(day.isBefore(LocalDate.now()) ? LocalDate.now() : day));
        loading = false;
        fillDoctors();
        if (existing != null) {
            setTitle("Reschedule appointment");
            lblHeading.setText("Reschedule appointment");
            lblHeadingSub.setText("Currently " + Formats.dateTime(existing.getDateTime()));
            btnSave.setText("Move");
            for (int i = 0; i < patients.size(); i++) {
                if (patients.get(i).getId().equals(existing.getPatientId())) {
                    cmbPatient.setSelectedIndex(i);
                }
            }
            for (int i = 0; i < shownDoctors.size(); i++) {
                if (shownDoctors.get(i).getId().equals(existing.getDoctorId())) {
                    cmbDoctor.setSelectedIndex(i);
                }
            }
            cmbPatient.setEnabled(false);
            cmbDepartment.setEnabled(false);
            cmbDoctor.setEnabled(false);
        }
        if (patients.isEmpty()) {
            lblError.setText("Register a patient first (Patients screen).");
            btnSave.setEnabled(false);
        }
        loadSlots();
        pack();
        setLocationRelativeTo(parent);
    }

    public Appointment getResult() {
        return result;
    }

    private void fillDoctors() {
        loading = true;
        String dep = cmbDepartment.getSelectedIndex() <= 0 ? null : cmbDepartment.getSelectedItem().toString();
        cmbDoctor.removeAllItems();
        shownDoctors.clear();
        for (Doctor d : allDoctors) {
            if (dep == null || dep.equalsIgnoreCase(d.getDepartment())) {
                shownDoctors.add(d);
                cmbDoctor.addItem("Dr. " + d.getName() + "  -  " + d.getDepartment() + "  ("
                        + Formats.time(d.getWorkStart()) + "-" + Formats.time(d.getWorkEnd()) + ")");
            }
        }
        loading = false;
    }

    /** Asks the service for the doctor's free times on the chosen day. */
    private void loadSlots() {
        if (loading) {
            return;
        }
        cmbSlot.removeAllItems();
        slots.clear();
        lblError.setText(" ");
        if (cmbDoctor.getSelectedIndex() < 0) {
            lblSlotInfo.setText("No active doctor in this department.");
            return;
        }
        LocalDate date;
        try {
            date = Formats.parseDate(txtDay.getText(), "Day");
        } catch (IllegalArgumentException e) {
            lblSlotInfo.setText(e.getMessage());
            return;
        }
        Doctor doctor = shownDoctors.get(cmbDoctor.getSelectedIndex());
        List<LocalTime> free = Services.appointments().getAvailableSlots(doctor.getId(), date,
                existing == null ? null : existing.getId());
        for (LocalTime t : free) {
            boolean past = date.atTime(t).isBefore(java.time.LocalDateTime.now());
            if (!past) {
                slots.add(t);
                cmbSlot.addItem(Formats.time(t));
            }
        }
        lblSlotInfo.setText(slots.isEmpty() ? "No free times on this day - try another day."
                : slots.size() + " free times. Each visit takes " + doctor.getAppointmentDurationMinutes() + " minutes.");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cardForm = new javax.swing.JPanel();
        lblHeading = new javax.swing.JLabel();
        lblHeadingSub = new javax.swing.JLabel();
        lblPatient = new javax.swing.JLabel();
        cmbPatient = new javax.swing.JComboBox<String>();
        lblDepartment = new javax.swing.JLabel();
        lblDoctor = new javax.swing.JLabel();
        cmbDepartment = new javax.swing.JComboBox<String>();
        cmbDoctor = new javax.swing.JComboBox<String>();
        lblDay = new javax.swing.JLabel();
        lblSlot = new javax.swing.JLabel();
        txtDay = new javax.swing.JTextField();
        cmbSlot = new javax.swing.JComboBox<String>();
        lblSlotInfo = new javax.swing.JLabel();
        lblError = new javax.swing.JLabel();
        btnCancel = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Appointment");

        cardForm.setBackground(new java.awt.Color(255, 255, 255));

        lblHeading.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblHeading.setForeground(new java.awt.Color(30, 43, 42));
        lblHeading.setText("Book appointment");

        lblHeadingSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblHeadingSub.setForeground(new java.awt.Color(107, 127, 124));
        lblHeadingSub.setText("Pick a doctor and day, then one of the free times");

        lblPatient.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPatient.setForeground(new java.awt.Color(107, 127, 124));
        lblPatient.setText("Patient");

        cmbPatient.setBackground(new java.awt.Color(255, 255, 255));
        cmbPatient.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbPatient.setForeground(new java.awt.Color(30, 43, 42));
        cmbPatient.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Patient" }));

        lblDepartment.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDepartment.setForeground(new java.awt.Color(107, 127, 124));
        lblDepartment.setText("Department");

        lblDoctor.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDoctor.setForeground(new java.awt.Color(107, 127, 124));
        lblDoctor.setText("Doctor");

        cmbDepartment.setBackground(new java.awt.Color(255, 255, 255));
        cmbDepartment.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbDepartment.setForeground(new java.awt.Color(30, 43, 42));
        cmbDepartment.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All departments" }));
        cmbDepartment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbDepartmentActionPerformed(evt);
            }
        });

        cmbDoctor.setBackground(new java.awt.Color(255, 255, 255));
        cmbDoctor.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbDoctor.setForeground(new java.awt.Color(30, 43, 42));
        cmbDoctor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Doctor" }));
        cmbDoctor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbDoctorActionPerformed(evt);
            }
        });

        lblDay.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDay.setForeground(new java.awt.Color(107, 127, 124));
        lblDay.setText("Day (yyyy-mm-dd)");

        lblSlot.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblSlot.setForeground(new java.awt.Color(107, 127, 124));
        lblSlot.setText("Free times");

        txtDay.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDay.setForeground(new java.awt.Color(30, 43, 42));
        txtDay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDayActionPerformed(evt);
            }
        });

        cmbSlot.setBackground(new java.awt.Color(255, 255, 255));
        cmbSlot.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbSlot.setForeground(new java.awt.Color(30, 43, 42));
        cmbSlot.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "--:--" }));

        lblSlotInfo.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblSlotInfo.setForeground(new java.awt.Color(107, 127, 124));
        lblSlotInfo.setText(" ");

        lblError.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblError.setForeground(new java.awt.Color(220, 76, 76));
        lblError.setText(" ");

        btnCancel.setBackground(new java.awt.Color(230, 245, 242));
        btnCancel.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCancel.setForeground(new java.awt.Color(11, 118, 108));
        btnCancel.setText("Close");
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
            }
        });

        btnSave.setBackground(new java.awt.Color(15, 148, 136));
        btnSave.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSave.setForeground(new java.awt.Color(255, 255, 255));
        btnSave.setText("Book");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout cardFormLayout = new javax.swing.GroupLayout(cardForm);
        cardForm.setLayout(cardFormLayout);
        cardFormLayout.setHorizontalGroup(
            cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(lblHeading, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(lblHeadingSub, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(lblPatient, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(cmbPatient, javax.swing.GroupLayout.PREFERRED_SIZE, 470, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(lblDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, 14)
                    .addComponent(lblDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, 276, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(cmbDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, 14)
                    .addComponent(cmbDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, 276, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(lblDay, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, 14)
                    .addComponent(lblSlot, javax.swing.GroupLayout.PREFERRED_SIZE, 276, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(txtDay, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, 14)
                    .addComponent(cmbSlot, javax.swing.GroupLayout.PREFERRED_SIZE, 276, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(lblSlotInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(lblError, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(10, 10, 10)
                    .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, 26))
        );
        cardFormLayout.setVerticalGroup(
            cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(24, 24, 24)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblHeading, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblHeadingSub, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(18, 18, 18)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblPatient, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(cmbPatient, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblDepartment, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblDoctor, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(cmbDepartment, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbDoctor, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblDay, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblSlot, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(txtDay, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbSlot, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(6, 6, 6)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblSlotInfo, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(8, 8, 8)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblError, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(btnCancel, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnSave, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(22, 22, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(cardForm, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(cardForm, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGap(16, 16, 16))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void cmbDepartmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbDepartmentActionPerformed
        if (!loading) {
            fillDoctors();
            loadSlots();
        }
    }//GEN-LAST:event_cmbDepartmentActionPerformed

    private void cmbDoctorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbDoctorActionPerformed
        loadSlots();
    }//GEN-LAST:event_cmbDoctorActionPerformed

    private void txtDayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDayActionPerformed
        loadSlots();
    }//GEN-LAST:event_txtDayActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        try {
            LocalDate date = Formats.parseDate(txtDay.getText(), "Day");
            if (cmbSlot.getSelectedIndex() < 0 || slots.isEmpty()) {
                loadSlots();
                throw new IllegalArgumentException("Choose one of the free times (press Enter in the day field to load them).");
            }
            if (cmbPatient.getSelectedIndex() < 0 || cmbDoctor.getSelectedIndex() < 0) {
                throw new IllegalArgumentException("Choose a patient and a doctor.");
            }
            java.time.LocalDateTime when = date.atTime(slots.get(cmbSlot.getSelectedIndex()));
            AppointmentService service = Services.appointments();
            if (existing == null) {
                result = Services.facade().bookAppointment(patients.get(cmbPatient.getSelectedIndex()).getId(),
                        shownDoctors.get(cmbDoctor.getSelectedIndex()).getId(), when);
            } else if (service.rescheduleAppointment(existing.getId(), when)) {
                result = Services.appointments().findAppointmentById(existing.getId());
            } else {
                throw new IllegalArgumentException("This appointment can no longer be rescheduled.");
            }
            dispose();
        } catch (IllegalArgumentException e) {
            lblError.setText(e.getMessage());
            loadSlots();
            lblError.setText(e.getMessage());
        }
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        dispose();
    }//GEN-LAST:event_btnCancelActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnSave;
    private javax.swing.JPanel cardForm;
    private javax.swing.JComboBox<String> cmbDepartment;
    private javax.swing.JComboBox<String> cmbDoctor;
    private javax.swing.JComboBox<String> cmbPatient;
    private javax.swing.JComboBox<String> cmbSlot;
    private javax.swing.JLabel lblDay;
    private javax.swing.JLabel lblDepartment;
    private javax.swing.JLabel lblDoctor;
    private javax.swing.JLabel lblError;
    private javax.swing.JLabel lblHeading;
    private javax.swing.JLabel lblHeadingSub;
    private javax.swing.JLabel lblPatient;
    private javax.swing.JLabel lblSlot;
    private javax.swing.JLabel lblSlotInfo;
    private javax.swing.JTextField txtDay;
    // End of variables declaration//GEN-END:variables
}
