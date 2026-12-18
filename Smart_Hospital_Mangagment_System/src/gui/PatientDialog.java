/*
 * Smart Hospital Management System - Programming II, Fall 2026
 * GUI form: open in NetBeans and use the Design tab to drag and drop components.
 */
package gui;

import gui.support.Formats;
import gui.support.Services;
import gui.support.Theme;
import java.time.LocalDate;
import model.Patient;
import service.PatientService;

/** Add or edit one patient. getSaved() returns the saved patient, or null if cancelled. */
public class PatientDialog extends javax.swing.JDialog {

    private final Patient existing;
    private Patient saved;

    public PatientDialog(java.awt.Frame parent, Patient existing) {
        super(parent, true);
        this.existing = existing;
        initComponents();
        Theme.apply(getContentPane());
        getRootPane().setDefaultButton(btnSave);
        if (existing != null) {
            setTitle("Edit patient");
            lblHeading.setText("Edit patient");
            lblHeadingSub.setText("Patient ID " + existing.getId());
            txtName.setText(existing.getName());
            txtPhone.setText(existing.getPhone());
            txtDob.setText(Formats.date(existing.getDateOfBirth()));
            txtAddress.setText(existing.getAddress());
            txtEmergency.setText(existing.getEmergencyContact());
        }
        pack();
        setLocationRelativeTo(parent);
    }

    public Patient getSaved() {
        return saved;
    }

    /** Checks the fields before they reach the service; returns an error text or null. */
    private String check() {
        String name = txtName.getText().trim();
        String phone = txtPhone.getText().trim();
        if (name.isEmpty()) {
            return "Enter the patient's full name.";
        }
        if (!name.matches("[\\p{L} .'-]+")) {
            return "The name may only contain letters, spaces, dots and dashes.";
        }
        if (!phone.matches("\\+?[0-9 ]{7,15}")) {
            return "Enter a valid phone number (7 to 15 digits).";
        }
        try {
            LocalDate dob = Formats.parseOptionalDate(txtDob.getText(), "Date of birth");
            if (dob != null && dob.isAfter(LocalDate.now())) {
                return "Date of birth cannot be in the future.";
            }
            if (dob != null && dob.isBefore(LocalDate.now().minusYears(130))) {
                return "Date of birth is too far in the past.";
            }
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
        return null;
    }

    /** True if another patient already has this phone number. */
    private boolean phoneTaken(PatientService service, String phone) {
        for (Patient p : service.getAllPatients()) {
            boolean same = existing != null && p.getId().equals(existing.getId());
            if (!same && p.getPhone().replace(" ", "").equals(phone.replace(" ", ""))) {
                return true;
            }
        }
        return false;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cardForm = new javax.swing.JPanel();
        lblHeading = new javax.swing.JLabel();
        lblHeadingSub = new javax.swing.JLabel();
        lblName = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        lblPhone = new javax.swing.JLabel();
        lblDob = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        txtDob = new javax.swing.JTextField();
        lblAddress = new javax.swing.JLabel();
        txtAddress = new javax.swing.JTextField();
        lblEmergency = new javax.swing.JLabel();
        txtEmergency = new javax.swing.JTextField();
        lblError = new javax.swing.JLabel();
        btnCancel = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Patient");

        cardForm.setBackground(new java.awt.Color(255, 255, 255));

        lblHeading.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblHeading.setForeground(new java.awt.Color(30, 43, 42));
        lblHeading.setText("New patient");

        lblHeadingSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblHeadingSub.setForeground(new java.awt.Color(107, 127, 124));
        lblHeadingSub.setText("Fields marked * are required");

        lblName.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblName.setForeground(new java.awt.Color(107, 127, 124));
        lblName.setText("Full name *");

        txtName.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtName.setForeground(new java.awt.Color(30, 43, 42));

        lblPhone.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPhone.setForeground(new java.awt.Color(107, 127, 124));
        lblPhone.setText("Phone *");

        lblDob.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDob.setForeground(new java.awt.Color(107, 127, 124));
        lblDob.setText("Date of birth (yyyy-mm-dd)");

        txtPhone.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtPhone.setForeground(new java.awt.Color(30, 43, 42));

        txtDob.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDob.setForeground(new java.awt.Color(30, 43, 42));

        lblAddress.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblAddress.setForeground(new java.awt.Color(107, 127, 124));
        lblAddress.setText("Address");

        txtAddress.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtAddress.setForeground(new java.awt.Color(30, 43, 42));

        lblEmergency.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblEmergency.setForeground(new java.awt.Color(107, 127, 124));
        lblEmergency.setText("Emergency contact (name and phone)");

        txtEmergency.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtEmergency.setForeground(new java.awt.Color(30, 43, 42));

        lblError.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblError.setForeground(new java.awt.Color(220, 76, 76));
        lblError.setText(" ");

        btnCancel.setBackground(new java.awt.Color(230, 245, 242));
        btnCancel.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCancel.setForeground(new java.awt.Color(11, 118, 108));
        btnCancel.setText("Cancel");
        btnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelActionPerformed(evt);
            }
        });

        btnSave.setBackground(new java.awt.Color(15, 148, 136));
        btnSave.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnSave.setForeground(new java.awt.Color(255, 255, 255));
        btnSave.setText("Save patient");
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
                    .addComponent(lblName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(lblPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(16, 16, 16)
                    .addComponent(lblDob, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(txtPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(16, 16, 16)
                    .addComponent(txtDob, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(lblAddress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(txtAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(lblEmergency, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(txtEmergency, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                        .addComponent(lblName, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(txtName, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblPhone, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblDob, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(txtPhone, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtDob, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblAddress, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(txtAddress, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblEmergency, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(txtEmergency, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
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

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        String problem = check();
        if (problem != null) {
            lblError.setText(problem);
            return;
        }
        PatientService service = Services.patients();
        if (phoneTaken(service, txtPhone.getText().trim())) {
            lblError.setText("Another patient is already registered with this phone number.");
            return;
        }
        LocalDate dob = Formats.parseOptionalDate(txtDob.getText(), "Date of birth");
        try {
            if (existing == null) {
                saved = service.registerPatient(txtName.getText(), txtPhone.getText(), txtAddress.getText(),
                        dob, txtEmergency.getText());
            } else if (service.updatePatient(existing.getId(), txtName.getText(), txtPhone.getText(),
                    txtAddress.getText(), dob, txtEmergency.getText())) {
                saved = service.findPatientById(existing.getId());
            } else {
                lblError.setText("This patient no longer exists.");
                return;
            }
            dispose();
        } catch (IllegalArgumentException e) {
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
    private javax.swing.JLabel lblAddress;
    private javax.swing.JLabel lblDob;
    private javax.swing.JLabel lblEmergency;
    private javax.swing.JLabel lblError;
    private javax.swing.JLabel lblHeading;
    private javax.swing.JLabel lblHeadingSub;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JTextField txtAddress;
    private javax.swing.JTextField txtDob;
    private javax.swing.JTextField txtEmergency;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtPhone;
    // End of variables declaration//GEN-END:variables
}
