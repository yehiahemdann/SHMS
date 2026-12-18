/*
 * Smart Hospital Management System - Programming II, Fall 2026
 * GUI form: open in NetBeans and use the Design tab to drag and drop components.
 */
package gui;

import gui.support.Formats;
import gui.support.Services;
import gui.support.Theme;
import java.time.LocalTime;
import model.Department;
import model.Doctor;
import service.DoctorService;

/** Add or edit a doctor. The doctor is built with DoctorBuilder inside DoctorService. */
public class DoctorDialog extends javax.swing.JDialog {

    private final Doctor existing;
    private boolean saved;

    public DoctorDialog(java.awt.Frame parent, Doctor existing) {
        super(parent, true);
        this.existing = existing;
        initComponents();
        Theme.apply(getContentPane());
        getRootPane().setDefaultButton(btnSave);
        cmbDepartment.removeAllItems();
        for (Department d : Services.doctors().getAllDepartments()) {
            cmbDepartment.addItem(d.getName());
        }
        if (existing == null) {
            txtStart.setText("09:00");
            txtEnd.setText("15:00");
            txtSlot.setText("30");
            txtFee.setText("300");
        } else {
            setTitle("Edit doctor");
            lblHeading.setText("Edit Dr. " + existing.getName());
            lblHeadingSub.setText("Doctor ID " + existing.getId() + (existing.isActive() ? "" : "  (inactive)"));
            txtName.setText(existing.getName());
            cmbDepartment.setSelectedItem(existing.getDepartment());
            txtSpecialty.setText(existing.getSpecialty());
            txtStart.setText(Formats.time(existing.getWorkStart()));
            txtEnd.setText(Formats.time(existing.getWorkEnd()));
            txtSlot.setText(String.valueOf(existing.getAppointmentDurationMinutes()));
            txtFee.setText(String.valueOf(existing.getConsultationFee()));
        }
        pack();
        setLocationRelativeTo(parent);
    }

    public boolean isSaved() {
        return saved;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cardForm = new javax.swing.JPanel();
        lblHeading = new javax.swing.JLabel();
        lblHeadingSub = new javax.swing.JLabel();
        lblName = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        lblDepartment = new javax.swing.JLabel();
        lblSpecialty = new javax.swing.JLabel();
        cmbDepartment = new javax.swing.JComboBox<String>();
        txtSpecialty = new javax.swing.JTextField();
        lblStart = new javax.swing.JLabel();
        lblEnd = new javax.swing.JLabel();
        lblSlot = new javax.swing.JLabel();
        lblFee = new javax.swing.JLabel();
        txtStart = new javax.swing.JTextField();
        txtEnd = new javax.swing.JTextField();
        txtSlot = new javax.swing.JTextField();
        txtFee = new javax.swing.JTextField();
        lblError = new javax.swing.JLabel();
        btnCancel = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Doctor");

        cardForm.setBackground(new java.awt.Color(255, 255, 255));

        lblHeading.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblHeading.setForeground(new java.awt.Color(30, 43, 42));
        lblHeading.setText("New doctor");

        lblHeadingSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblHeadingSub.setForeground(new java.awt.Color(107, 127, 124));
        lblHeadingSub.setText("All fields are required");

        lblName.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblName.setForeground(new java.awt.Color(107, 127, 124));
        lblName.setText("Full name");

        txtName.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtName.setForeground(new java.awt.Color(30, 43, 42));

        lblDepartment.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDepartment.setForeground(new java.awt.Color(107, 127, 124));
        lblDepartment.setText("Department");

        lblSpecialty.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblSpecialty.setForeground(new java.awt.Color(107, 127, 124));
        lblSpecialty.setText("Specialty");

        cmbDepartment.setBackground(new java.awt.Color(255, 255, 255));
        cmbDepartment.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbDepartment.setForeground(new java.awt.Color(30, 43, 42));
        cmbDepartment.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Cardiology" }));

        txtSpecialty.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtSpecialty.setForeground(new java.awt.Color(30, 43, 42));

        lblStart.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblStart.setForeground(new java.awt.Color(107, 127, 124));
        lblStart.setText("Starts (HH:mm)");

        lblEnd.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblEnd.setForeground(new java.awt.Color(107, 127, 124));
        lblEnd.setText("Ends (HH:mm)");

        lblSlot.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblSlot.setForeground(new java.awt.Color(107, 127, 124));
        lblSlot.setText("Slot (minutes)");

        lblFee.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblFee.setForeground(new java.awt.Color(107, 127, 124));
        lblFee.setText("Fee (EGP)");

        txtStart.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtStart.setForeground(new java.awt.Color(30, 43, 42));

        txtEnd.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtEnd.setForeground(new java.awt.Color(30, 43, 42));

        txtSlot.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtSlot.setForeground(new java.awt.Color(30, 43, 42));

        txtFee.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtFee.setForeground(new java.awt.Color(30, 43, 42));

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
        btnSave.setText("Save doctor");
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
                    .addComponent(lblDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(16, 16, 16)
                    .addComponent(lblSpecialty, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(cmbDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(16, 16, 16)
                    .addComponent(txtSpecialty, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(lblStart, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, 14)
                    .addComponent(lblEnd, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, 14)
                    .addComponent(lblSlot, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, 14)
                    .addComponent(lblFee, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(txtStart, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, 14)
                    .addComponent(txtEnd, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, 14)
                    .addComponent(txtSlot, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, 14)
                    .addComponent(txtFee, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                        .addComponent(lblDepartment, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblSpecialty, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(cmbDepartment, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtSpecialty, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblStart, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblEnd, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblSlot, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblFee, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(txtStart, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtEnd, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtSlot, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtFee, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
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
        try {
            if (cmbDepartment.getSelectedItem() == null) {
                throw new IllegalArgumentException("Add a department first (Doctors screen, Departments).");
            }
            String department = cmbDepartment.getSelectedItem().toString();
            LocalTime start = Formats.parseTime(txtStart.getText(), "Start time");
            LocalTime end = Formats.parseTime(txtEnd.getText(), "End time");
            int slot = Formats.parseInt(txtSlot.getText(), "Slot length");
            double fee = Formats.parseMoney(txtFee.getText(), "Fee");
            DoctorService service = Services.doctors();
            if (existing == null) {
                service.addDoctor(txtName.getText(), department, txtSpecialty.getText(), start, end, slot, fee);
            } else if (!service.updateDoctor(existing.getId(), txtName.getText(), department, txtSpecialty.getText(),
                    start, end, slot, fee)) {
                throw new IllegalArgumentException("This doctor no longer exists.");
            }
            saved = true;
            dispose();
        } catch (IllegalArgumentException | IllegalStateException e) {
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
    private javax.swing.JLabel lblDepartment;
    private javax.swing.JLabel lblEnd;
    private javax.swing.JLabel lblError;
    private javax.swing.JLabel lblFee;
    private javax.swing.JLabel lblHeading;
    private javax.swing.JLabel lblHeadingSub;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblSlot;
    private javax.swing.JLabel lblSpecialty;
    private javax.swing.JLabel lblStart;
    private javax.swing.JTextField txtEnd;
    private javax.swing.JTextField txtFee;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtSlot;
    private javax.swing.JTextField txtSpecialty;
    private javax.swing.JTextField txtStart;
    // End of variables declaration//GEN-END:variables
}
