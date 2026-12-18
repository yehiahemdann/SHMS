/*
 * Smart Hospital Management System - Programming II, Fall 2026
 * GUI form: open in NetBeans and use the Design tab to drag and drop components.
 */
package gui;

import gui.support.Directory;
import gui.support.Formats;
import gui.support.Refreshable;
import gui.support.Services;
import gui.support.Session;
import gui.support.Tables;
import gui.support.Theme;
import gui.support.Ui;
import java.util.ArrayList;
import java.util.List;
import model.Consultation;
import model.Medication;
import model.Patient;
import model.Prescription;
import model.PrescriptionItem;
import model.UserRole;

/** Pharmacist screen: stock levels with low-stock warnings, and dispensing (also partial). */
public class PharmacyPanel extends javax.swing.JPanel implements Refreshable {

    private final Session session;

    public PharmacyPanel(Session session) {
        this.session = session;
        initComponents();
        Theme.apply(this);
        chkPendingOnly.setSelected(true);
        Tables.widths(tblInventory, 110, 260, 90, 100, 90);
        Tables.widths(tblPrescriptions, 110, 90, 140, 150, 70, 110, 50, 80, 70, 95, 110);
        txtDispenseQty.setText("1");
    }

    @Override
    public void refresh() {
        Directory dir = new Directory();
        List<Object[]> inv = new ArrayList<>();
        int low = 0;
        for (Medication m : dir.medications()) {
            String status = m.getQuantityInStock() == 0 ? "OUT" : m.isLowStock() ? "LOW" : "OK";
            low += m.isLowStock() ? 1 : 0;
            inv.add(new Object[]{m.getId(), m.getName(), m.getQuantityInStock(), m.getReorderThreshold(), status});
        }
        Tables.fill(tblInventory, inv);
        lblLowCount.setText(low == 0 ? "" : low + " at or below reorder level");
        List<Object[]> rx = new ArrayList<>();
        for (Prescription p : dir.prescriptions()) {
            Consultation c = dir.consultation(p.getConsultationId());
            Patient patient = c == null ? null : dir.patientOfConsultation(c);
            for (PrescriptionItem item : p.getItems()) {
                boolean pending = item.getQuantityDispensed() == 0;
                if (chkPendingOnly.isSelected() && !pending) {
                    continue;
                }
                Medication m = dir.medication(item.getMedicationId());
                rx.add(new Object[]{p.getId(), c == null ? "" : Formats.date(c.getDateTime().toLocalDate()),
                    patient == null ? "?" : patient.getName(), dir.medicationName(item.getMedicationId()),
                    item.getDosage(), item.getFrequency(), item.getDurationDays(), item.getQuantityDispensed(),
                    m == null ? 0 : m.getQuantityInStock(), pending ? "PENDING" : "DISPENSED", item.getMedicationId()});
            }
        }
        Tables.fill(tblPrescriptions, rx);
        lblRxHint.setText(rx.isEmpty() ? "No prescriptions waiting. Doctors' prescriptions appear here after the consultation."
                : "Select a line, type the quantity and click Dispense. You can dispense part now and the rest later.");
    }

    private java.awt.Frame owner() {
        return (java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblInventoryTitle = new javax.swing.JLabel();
        lblLowCount = new javax.swing.JLabel();
        lblStockQty = new javax.swing.JLabel();
        txtStockQty = new javax.swing.JTextField();
        btnAddStock = new javax.swing.JButton();
        btnNewMedication = new javax.swing.JButton();
        cardInventory = new javax.swing.JPanel();
        scrInventory = new javax.swing.JScrollPane();
        tblInventory = new javax.swing.JTable();
        lblRxTitle = new javax.swing.JLabel();
        chkPendingOnly = new javax.swing.JCheckBox();
        lblDispenseQty = new javax.swing.JLabel();
        txtDispenseQty = new javax.swing.JTextField();
        btnDispense = new javax.swing.JButton();
        cardPrescriptions = new javax.swing.JPanel();
        scrPrescriptions = new javax.swing.JScrollPane();
        tblPrescriptions = new javax.swing.JTable();
        lblRxHint = new javax.swing.JLabel();

        setBackground(new java.awt.Color(242, 247, 246));

        lblInventoryTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblInventoryTitle.setForeground(new java.awt.Color(30, 43, 42));
        lblInventoryTitle.setText("Medication inventory");

        lblLowCount.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblLowCount.setForeground(new java.awt.Color(220, 76, 76));
        lblLowCount.setText(" ");

        lblStockQty.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblStockQty.setForeground(new java.awt.Color(107, 127, 124));
        lblStockQty.setText("Quantity");

        txtStockQty.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtStockQty.setForeground(new java.awt.Color(30, 43, 42));

        btnAddStock.setBackground(new java.awt.Color(230, 245, 242));
        btnAddStock.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnAddStock.setForeground(new java.awt.Color(11, 118, 108));
        btnAddStock.setText("Add stock to selected");
        btnAddStock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddStockActionPerformed(evt);
            }
        });

        btnNewMedication.setBackground(new java.awt.Color(15, 148, 136));
        btnNewMedication.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnNewMedication.setForeground(new java.awt.Color(255, 255, 255));
        btnNewMedication.setText("+  New medication");
        btnNewMedication.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNewMedicationActionPerformed(evt);
            }
        });

        cardInventory.setBackground(new java.awt.Color(255, 255, 255));


        tblInventory.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Medication", "In stock", "Reorder level", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrInventory.setViewportView(tblInventory);

        javax.swing.GroupLayout cardInventoryLayout = new javax.swing.GroupLayout(cardInventory);
        cardInventory.setLayout(cardInventoryLayout);
        cardInventoryLayout.setHorizontalGroup(
            cardInventoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardInventoryLayout.createSequentialGroup()
                    .addGap(4, 4, 4)
                    .addComponent(scrInventory, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(4, 4, 4))
        );
        cardInventoryLayout.setVerticalGroup(
            cardInventoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardInventoryLayout.createSequentialGroup()
                    .addGap(4, 4, 4)
                    .addGroup(cardInventoryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrInventory, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE))
                    .addGap(6, 6, 6))
        );

        lblRxTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblRxTitle.setForeground(new java.awt.Color(30, 43, 42));
        lblRxTitle.setText("Prescriptions to dispense");

        chkPendingOnly.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        chkPendingOnly.setForeground(new java.awt.Color(30, 43, 42));
        chkPendingOnly.setText("Only not dispensed yet");
        chkPendingOnly.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkPendingOnlyActionPerformed(evt);
            }
        });

        lblDispenseQty.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblDispenseQty.setForeground(new java.awt.Color(107, 127, 124));
        lblDispenseQty.setText("Quantity");

        txtDispenseQty.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDispenseQty.setForeground(new java.awt.Color(30, 43, 42));

        btnDispense.setBackground(new java.awt.Color(15, 148, 136));
        btnDispense.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnDispense.setForeground(new java.awt.Color(255, 255, 255));
        btnDispense.setText("Dispense selected");
        btnDispense.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDispenseActionPerformed(evt);
            }
        });

        cardPrescriptions.setBackground(new java.awt.Color(255, 255, 255));


        tblPrescriptions.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Prescription", "Date", "Patient", "Medication", "Dosage", "Frequency", "Days", "Dispensed", "In stock", "Status", "Medication ID"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrPrescriptions.setViewportView(tblPrescriptions);

        javax.swing.GroupLayout cardPrescriptionsLayout = new javax.swing.GroupLayout(cardPrescriptions);
        cardPrescriptions.setLayout(cardPrescriptionsLayout);
        cardPrescriptionsLayout.setHorizontalGroup(
            cardPrescriptionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardPrescriptionsLayout.createSequentialGroup()
                    .addGap(4, 4, 4)
                    .addComponent(scrPrescriptions, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(4, 4, 4))
        );
        cardPrescriptionsLayout.setVerticalGroup(
            cardPrescriptionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardPrescriptionsLayout.createSequentialGroup()
                    .addGap(4, 4, 4)
                    .addGroup(cardPrescriptionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrPrescriptions, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE))
                    .addGap(6, 6, 6))
        );

        lblRxHint.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblRxHint.setForeground(new java.awt.Color(107, 127, 124));
        lblRxHint.setText(" ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(lblInventoryTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(10, 10, 10)
                    .addComponent(lblLowCount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(lblStockQty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(txtStockQty, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnAddStock, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(16, 16, 16)
                    .addComponent(btnNewMedication, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(28, 28, 28))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(cardInventory, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(28, 28, 28))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(lblRxTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, 14)
                    .addComponent(chkPendingOnly, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(lblDispenseQty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(txtDispenseQty, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnDispense, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(28, 28, 28))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(cardPrescriptions, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(28, 28, 28))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(lblRxHint, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(28, 28, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblInventoryTitle, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblLowCount, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblStockQty, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtStockQty, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnAddStock, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnNewMedication, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(cardInventory, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE))
                    .addGap(22, 22, 22)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblRxTitle, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(chkPendingOnly, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblDispenseQty, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtDispenseQty, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnDispense, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(cardPrescriptions, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE))
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblRxHint, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void chkPendingOnlyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkPendingOnlyActionPerformed
        refresh();
    }//GEN-LAST:event_chkPendingOnlyActionPerformed

    private void btnNewMedicationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNewMedicationActionPerformed
        MedicationDialog dialog = new MedicationDialog(owner());
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            refresh();
            Ui.success(this, "Medication added to the inventory.");
        }
    }//GEN-LAST:event_btnNewMedicationActionPerformed

    private void btnAddStockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddStockActionPerformed
        String id = Tables.selected(tblInventory, 0);
        if (id == null) {
            Ui.warn(this, "Select a medication in the inventory first.");
            return;
        }
        if (Ui.run(this, () -> {
            session.require("change stock", UserRole.PHARMACIST, UserRole.ADMINISTRATOR);
            int qty = Formats.parseInt(txtStockQty.getText(), "Quantity");
            if (!Services.pharmacy().addStock(id, qty)) {
                throw new IllegalArgumentException("This medication no longer exists.");
            }
        })) {
            Ui.success(this, "Added " + txtStockQty.getText().trim() + " to " + Tables.selected(tblInventory, 1) + ".");
            txtStockQty.setText("");
            refresh();
        }
    }//GEN-LAST:event_btnAddStockActionPerformed

    private void btnDispenseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDispenseActionPerformed
        String prescription = Tables.selected(tblPrescriptions, 0);
        if (prescription == null) {
            Ui.warn(this, "Select a prescription line first.");
            return;
        }
        String medication = Tables.selected(tblPrescriptions, 10);
        String name = Tables.selected(tblPrescriptions, 3);
        if (Ui.run(this, () -> {
            session.require("dispense medication", UserRole.PHARMACIST);
            int qty = Formats.parseInt(txtDispenseQty.getText(), "Quantity");
            Services.pharmacy().dispenseMedication(prescription, medication, qty);
        })) {
            Ui.success(this, "Dispensed " + txtDispenseQty.getText().trim() + " x " + name + ".");
            refresh();
        }
    }//GEN-LAST:event_btnDispenseActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddStock;
    private javax.swing.JButton btnDispense;
    private javax.swing.JButton btnNewMedication;
    private javax.swing.JPanel cardInventory;
    private javax.swing.JPanel cardPrescriptions;
    private javax.swing.JCheckBox chkPendingOnly;
    private javax.swing.JLabel lblDispenseQty;
    private javax.swing.JLabel lblInventoryTitle;
    private javax.swing.JLabel lblLowCount;
    private javax.swing.JLabel lblRxHint;
    private javax.swing.JLabel lblRxTitle;
    private javax.swing.JLabel lblStockQty;
    private javax.swing.JScrollPane scrInventory;
    private javax.swing.JScrollPane scrPrescriptions;
    private javax.swing.JTable tblInventory;
    private javax.swing.JTable tblPrescriptions;
    private javax.swing.JTextField txtDispenseQty;
    private javax.swing.JTextField txtStockQty;
    // End of variables declaration//GEN-END:variables
}
