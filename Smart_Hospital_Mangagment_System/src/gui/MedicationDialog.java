/*
 * Smart Hospital Management System - Programming II, Fall 2026
 * GUI form: open in NetBeans and use the Design tab to drag and drop components.
 */
package gui;

import gui.support.Formats;
import gui.support.Services;
import gui.support.Theme;

/** Adds a medication to the pharmacy inventory. */
public class MedicationDialog extends javax.swing.JDialog {

    private boolean saved;

    public MedicationDialog(java.awt.Frame parent) {
        super(parent, true);
        initComponents();
        Theme.apply(getContentPane());
        getRootPane().setDefaultButton(btnSave);
        txtStock.setText("0");
        txtReorder.setText("10");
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
        lblStock = new javax.swing.JLabel();
        lblReorder = new javax.swing.JLabel();
        txtStock = new javax.swing.JTextField();
        txtReorder = new javax.swing.JTextField();
        lblError = new javax.swing.JLabel();
        btnCancel = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Medication");

        cardForm.setBackground(new java.awt.Color(255, 255, 255));

        lblHeading.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblHeading.setForeground(new java.awt.Color(30, 43, 42));
        lblHeading.setText("New medication");

        lblHeadingSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblHeadingSub.setForeground(new java.awt.Color(107, 127, 124));
        lblHeadingSub.setText("It will be warned about when stock reaches the reorder level");

        lblName.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblName.setForeground(new java.awt.Color(107, 127, 124));
        lblName.setText("Name and strength");

        txtName.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtName.setForeground(new java.awt.Color(30, 43, 42));

        lblStock.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblStock.setForeground(new java.awt.Color(107, 127, 124));
        lblStock.setText("Starting stock");

        lblReorder.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblReorder.setForeground(new java.awt.Color(107, 127, 124));
        lblReorder.setText("Reorder level");

        txtStock.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtStock.setForeground(new java.awt.Color(30, 43, 42));

        txtReorder.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtReorder.setForeground(new java.awt.Color(30, 43, 42));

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
        btnSave.setText("Add medication");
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
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(lblStock, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(16, 16, 16)
                    .addComponent(lblReorder, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(26, 26, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(26, 26, 26)
                    .addComponent(txtStock, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(16, 16, 16)
                    .addComponent(txtReorder, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                    .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                        .addComponent(lblStock, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblReorder, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(txtStock, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtReorder, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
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
            for (model.Medication m : Services.pharmacy().getAllMedications()) {
                if (m.getName().equalsIgnoreCase(txtName.getText().trim())) {
                    throw new IllegalArgumentException("This medication is already in the inventory.");
                }
            }
            Services.pharmacy().addMedication(txtName.getText(), Formats.parseInt(txtStock.getText(), "Starting stock"),
                    Formats.parseInt(txtReorder.getText(), "Reorder level"));
            saved = true;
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
    private javax.swing.JLabel lblError;
    private javax.swing.JLabel lblHeading;
    private javax.swing.JLabel lblHeadingSub;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblReorder;
    private javax.swing.JLabel lblStock;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtReorder;
    private javax.swing.JTextField txtStock;
    // End of variables declaration//GEN-END:variables
}
