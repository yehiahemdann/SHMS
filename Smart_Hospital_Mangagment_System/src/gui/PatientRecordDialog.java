/*
 * Smart Hospital Management System - Programming II, Fall 2026
 * GUI form: open in NetBeans and use the Design tab to drag and drop components.
 */
package gui;

import gui.support.Directory;
import gui.support.Formats;
import gui.support.Tables;
import gui.support.Theme;
import java.util.ArrayList;
import java.util.List;
import model.Appointment;
import model.Consultation;
import model.Invoice;
import model.Patient;
import model.Prescription;
import model.PrescriptionItem;

/** Read-only view of one patient's appointments, diagnoses, prescriptions and invoices. */
public class PatientRecordDialog extends javax.swing.JDialog {

    public PatientRecordDialog(java.awt.Frame parent, Patient patient) {
        super(parent, true);
        initComponents();
        Theme.apply(getContentPane());
        load(patient);
        pack();
        setLocationRelativeTo(parent);
    }

    private void load(Patient p) {
        Directory dir = new Directory();
        lblName.setText(p.getName());
        int age = Formats.age(p.getDateOfBirth());
        lblInfo.setText(p.getId() + "   |   " + (age < 0 ? "age unknown" : age + " years") + "   |   " + p.getPhone()
                + (p.getEmergencyContact().isEmpty() ? "" : "   |   Emergency: " + p.getEmergencyContact()));
        List<Object[]> appts = new ArrayList<>();
        List<Object[]> history = new ArrayList<>();
        List<Object[]> invoices = new ArrayList<>();
        for (Appointment a : dir.appointments()) {
            if (!a.getPatientId().equals(p.getId())) {
                continue;
            }
            appts.add(new Object[]{Formats.date(a.getDateTime().toLocalDate()), Formats.time(a.getDateTime().toLocalTime()),
                dir.doctorName(a.getDoctorId()), a.getStatus().name()});
            Consultation c = dir.consultationOfAppointment(a.getId());
            if (c != null) {
                history.add(new Object[]{Formats.date(c.getDateTime().toLocalDate()), c.getDiagnosis(), c.getVitalSigns(),
                    medicationText(dir, c)});
            }
        }
        for (Invoice i : dir.invoices()) {
            if (i.getPatientId().equals(p.getId())) {
                invoices.add(new Object[]{i.getId(), Formats.date(i.getIssueDate()), Formats.money(i.getTotalAmount()),
                    Formats.money(i.getAmountPaid()), Formats.money(i.getRemainingBalance()), i.getStatus().name()});
            }
        }
        Tables.fill(tblAppointments, appts);
        Tables.fill(tblHistory, history);
        Tables.fill(tblInvoices, invoices);
        lblAppointments.setText("Appointments (" + appts.size() + ")");
        lblHistory.setText(history.isEmpty() ? "Diagnoses and prescriptions (no consultations yet)"
                : "Diagnoses and prescriptions (" + history.size() + ")");
        lblInvoices.setText("Invoices (" + invoices.size() + ")");
    }

    static String medicationText(Directory dir, Consultation c) {
        StringBuilder s = new StringBuilder();
        for (Prescription pr : dir.prescriptions()) {
            if (!pr.getConsultationId().equals(c.getId())) {
                continue;
            }
            for (PrescriptionItem item : pr.getItems()) {
                s.append(s.length() == 0 ? "" : ", ").append(dir.medicationName(item.getMedicationId()))
                        .append(" ").append(item.getDosage());
            }
        }
        return s.length() == 0 ? "-" : s.toString();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cardRecord = new javax.swing.JPanel();
        lblName = new javax.swing.JLabel();
        lblInfo = new javax.swing.JLabel();
        lblAppointments = new javax.swing.JLabel();
        scrAppointments = new javax.swing.JScrollPane();
        tblAppointments = new javax.swing.JTable();
        lblHistory = new javax.swing.JLabel();
        scrHistory = new javax.swing.JScrollPane();
        tblHistory = new javax.swing.JTable();
        lblInvoices = new javax.swing.JLabel();
        scrInvoices = new javax.swing.JScrollPane();
        tblInvoices = new javax.swing.JTable();
        btnClose = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Medical record");

        cardRecord.setBackground(new java.awt.Color(255, 255, 255));

        lblName.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblName.setForeground(new java.awt.Color(30, 43, 42));
        lblName.setText("Patient");

        lblInfo.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblInfo.setForeground(new java.awt.Color(107, 127, 124));
        lblInfo.setText(" ");

        lblAppointments.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblAppointments.setForeground(new java.awt.Color(30, 43, 42));
        lblAppointments.setText("Appointments");


        tblAppointments.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Date", "Time", "Doctor", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrAppointments.setViewportView(tblAppointments);

        lblHistory.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblHistory.setForeground(new java.awt.Color(30, 43, 42));
        lblHistory.setText("Diagnoses and prescriptions");


        tblHistory.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Date", "Diagnosis", "Vital signs", "Prescribed medication"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrHistory.setViewportView(tblHistory);

        lblInvoices.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblInvoices.setForeground(new java.awt.Color(30, 43, 42));
        lblInvoices.setText("Invoices");


        tblInvoices.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Invoice", "Date", "Total", "Paid", "Balance", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrInvoices.setViewportView(tblInvoices);

        btnClose.setBackground(new java.awt.Color(230, 245, 242));
        btnClose.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnClose.setForeground(new java.awt.Color(11, 118, 108));
        btnClose.setText("Close");
        btnClose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCloseActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout cardRecordLayout = new javax.swing.GroupLayout(cardRecord);
        cardRecord.setLayout(cardRecordLayout);
        cardRecordLayout.setHorizontalGroup(
            cardRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardRecordLayout.createSequentialGroup()
                    .addGap(24, 24, 24)
                    .addComponent(lblName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(24, 24, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardRecordLayout.createSequentialGroup()
                    .addGap(24, 24, 24)
                    .addComponent(lblInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(24, 24, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardRecordLayout.createSequentialGroup()
                    .addGap(24, 24, 24)
                    .addComponent(lblAppointments, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(24, 24, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardRecordLayout.createSequentialGroup()
                    .addGap(24, 24, 24)
                    .addComponent(scrAppointments, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
                    .addGap(24, 24, 24))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardRecordLayout.createSequentialGroup()
                    .addGap(24, 24, 24)
                    .addComponent(lblHistory, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(24, 24, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardRecordLayout.createSequentialGroup()
                    .addGap(24, 24, 24)
                    .addComponent(scrHistory, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
                    .addGap(24, 24, 24))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardRecordLayout.createSequentialGroup()
                    .addGap(24, 24, 24)
                    .addComponent(lblInvoices, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(24, 24, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardRecordLayout.createSequentialGroup()
                    .addGap(24, 24, 24)
                    .addComponent(scrInvoices, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
                    .addGap(24, 24, 24))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardRecordLayout.createSequentialGroup()
                    .addGap(24, 24, 24)
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(24, 24, 24))
        );
        cardRecordLayout.setVerticalGroup(
            cardRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardRecordLayout.createSequentialGroup()
                    .addGap(22, 22, 22)
                    .addGroup(cardRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblName, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblInfo, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(16, 16, 16)
                    .addGroup(cardRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblAppointments, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(6, 6, 6)
                    .addGroup(cardRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrAppointments, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE))
                    .addGap(14, 14, 14)
                    .addGroup(cardRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblHistory, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(6, 6, 6)
                    .addGroup(cardRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrHistory, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
                    .addGap(14, 14, 14)
                    .addGroup(cardRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblInvoices, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(6, 6, 6)
                    .addGroup(cardRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrInvoices, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE))
                    .addGap(16, 16, 16)
                    .addGroup(cardRecordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(btnClose, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(20, 20, 20))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(cardRecord, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(cardRecord, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGap(16, 16, 16))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCloseActionPerformed
        dispose();
    }//GEN-LAST:event_btnCloseActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClose;
    private javax.swing.JPanel cardRecord;
    private javax.swing.JLabel lblAppointments;
    private javax.swing.JLabel lblHistory;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblInvoices;
    private javax.swing.JLabel lblName;
    private javax.swing.JScrollPane scrAppointments;
    private javax.swing.JScrollPane scrHistory;
    private javax.swing.JScrollPane scrInvoices;
    private javax.swing.JTable tblAppointments;
    private javax.swing.JTable tblHistory;
    private javax.swing.JTable tblInvoices;
    // End of variables declaration//GEN-END:variables
}
