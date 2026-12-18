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
import javax.swing.table.DefaultTableModel;
import model.Appointment;
import model.Consultation;
import model.Medication;
import model.Patient;
import model.PrescriptionItem;
import model.QueueEntry;
import model.QueueStatus;
import model.UserRole;

/**
 * Doctor's workspace for a patient whose consultation has started (from the queue):
 * history on the left; symptoms, vital signs, diagnosis, tests and prescription on the right.
 */
public class ConsultationPanel extends javax.swing.JPanel implements Refreshable {

    private final Session session;
    private final List<QueueEntry> visits = new ArrayList<>();
    private final List<Medication> medications = new ArrayList<>();
    private final List<PrescriptionItem> items = new ArrayList<>();
    private boolean loading;

    public ConsultationPanel(Session session) {
        this.session = session;
        initComponents();
        Theme.apply(this);
        Tables.widths(tblHistory, 80, 120, 120);
        txtFrequency.setToolTipText("For example: 3 times a day");
        txtBp.setToolTipText("For example: 120/80");
    }

    @Override
    public void refresh() {
        loading = true;
        String keep = current() == null ? null : current().getId();
        Directory dir = new Directory();
        visits.clear();
        cmbVisit.removeAllItems();
        for (QueueEntry e : Services.queue().getAllEntries()) {
            if (e.getStatus() == QueueStatus.IN_CONSULTATION) {
                Appointment a = dir.appointment(e.getAppointmentId());
                visits.add(e);
                cmbVisit.addItem("Token #" + e.getTokenNumber() + "  -  "
                        + (a == null ? "?" : dir.patientName(a.getPatientId()) + "  (" + dir.doctorName(a.getDoctorId()) + ")"));
            }
        }
        for (int i = 0; i < visits.size(); i++) {
            if (visits.get(i).getId().equals(keep)) {
                cmbVisit.setSelectedIndex(i);
            }
        }
        medications.clear();
        cmbMedication.removeAllItems();
        for (Medication m : Services.pharmacy().getAllMedications()) {
            medications.add(m);
            cmbMedication.addItem(m.getName() + (m.getQuantityInStock() == 0 ? "  (out of stock)" : ""));
        }
        loading = false;
        lblVisitInfo.setText(visits.isEmpty() ? "No consultation in progress. Start one from the Patient queue screen."
                : visits.size() + " consultation(s) in progress");
        showPatient();
    }

    private QueueEntry current() {
        int i = cmbVisit.getSelectedIndex();
        return i < 0 || i >= visits.size() ? null : visits.get(i);
    }

    private void showPatient() {
        QueueEntry e = current();
        boolean has = e != null;
        btnComplete.setEnabled(has);
        btnAddItem.setEnabled(has);
        Directory dir = new Directory();
        Appointment a = has ? dir.appointment(e.getAppointmentId()) : null;
        Patient p = a == null ? null : dir.patient(a.getPatientId());
        List<Object[]> rows = new ArrayList<>();
        if (p == null) {
            lblPatientName.setText("No patient selected");
            lblPatientMeta.setText("Call a patient and start the consultation");
            lblPatientContact.setText("from the Patient queue screen.");
        } else {
            int age = Formats.age(p.getDateOfBirth());
            lblPatientName.setText(p.getName());
            lblPatientMeta.setText(p.getId() + "   |   " + (age < 0 ? "age unknown" : age + " years"));
            lblPatientContact.setText(p.getPhone() + (p.getEmergencyContact().isEmpty() ? "" : "   |   " + p.getEmergencyContact()));
            for (Consultation c : dir.consultations()) {
                Patient owner = dir.patientOfConsultation(c);
                if (owner != null && owner.getId().equals(p.getId())) {
                    rows.add(new Object[]{Formats.date(c.getDateTime().toLocalDate()), c.getDiagnosis(),
                        PatientRecordDialog.medicationText(dir, c)});
                }
            }
        }
        Tables.fill(tblHistory, rows);
        lblHistoryTitle.setText(rows.isEmpty() ? "Previous visits (none)" : "Previous visits (" + rows.size() + ")");
    }

    private void clearForm() {
        for (javax.swing.text.JTextComponent t : new javax.swing.text.JTextComponent[]{txtSymptoms, txtBp, txtPulse, txtTemp,
            txtTests, txtDiagnosis, txtNotes, txtDosage, txtFrequency, txtDays, txtInstructions}) {
            t.setText("");
        }
        items.clear();
        ((DefaultTableModel) tblRx.getModel()).setRowCount(0);
    }

    /** Vital signs are optional, but if typed they must be realistic. */
    private String vitalSigns() {
        List<String> parts = new ArrayList<>();
        String bp = txtBp.getText().trim();
        if (!bp.isEmpty()) {
            if (!bp.matches("\\d{2,3}/\\d{2,3}")) {
                throw new IllegalArgumentException("Blood pressure must look like 120/80.");
            }
            parts.add("BP " + bp);
        }
        if (!txtPulse.getText().isBlank()) {
            int pulse = Formats.parseInt(txtPulse.getText(), "Pulse");
            if (pulse < 20 || pulse > 250) {
                throw new IllegalArgumentException("Pulse must be between 20 and 250 bpm.");
            }
            parts.add("Pulse " + pulse);
        }
        if (!txtTemp.getText().isBlank()) {
            double t = Formats.parseMoney(txtTemp.getText(), "Temperature");
            if (t < 30 || t > 45) {
                throw new IllegalArgumentException("Temperature must be between 30 and 45 C.");
            }
            parts.add("Temp " + t + " C");
        }
        return String.join(", ", parts);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblVisit = new javax.swing.JLabel();
        cmbVisit = new javax.swing.JComboBox<String>();
        btnReload = new javax.swing.JButton();
        lblVisitInfo = new javax.swing.JLabel();
        cardSummary = new javax.swing.JPanel();
        lblPatientName = new javax.swing.JLabel();
        lblPatientMeta = new javax.swing.JLabel();
        lblPatientContact = new javax.swing.JLabel();
        lblHistoryTitle = new javax.swing.JLabel();
        scrHistory = new javax.swing.JScrollPane();
        tblHistory = new javax.swing.JTable();
        cardForm = new javax.swing.JPanel();
        lblSymptoms = new javax.swing.JLabel();
        scrSymptoms = new javax.swing.JScrollPane();
        txtSymptoms = new javax.swing.JTextArea();
        lblBp = new javax.swing.JLabel();
        lblPulse = new javax.swing.JLabel();
        lblTemp = new javax.swing.JLabel();
        lblTests = new javax.swing.JLabel();
        txtBp = new javax.swing.JTextField();
        txtPulse = new javax.swing.JTextField();
        txtTemp = new javax.swing.JTextField();
        txtTests = new javax.swing.JTextField();
        lblDiagnosis = new javax.swing.JLabel();
        txtDiagnosis = new javax.swing.JTextField();
        lblNotes = new javax.swing.JLabel();
        scrNotes = new javax.swing.JScrollPane();
        txtNotes = new javax.swing.JTextArea();
        lblRxTitle = new javax.swing.JLabel();
        lblRxSub = new javax.swing.JLabel();
        lblMedication = new javax.swing.JLabel();
        lblDosage = new javax.swing.JLabel();
        lblFrequency = new javax.swing.JLabel();
        lblDays = new javax.swing.JLabel();
        lblInstructions = new javax.swing.JLabel();
        cmbMedication = new javax.swing.JComboBox<String>();
        txtDosage = new javax.swing.JTextField();
        txtFrequency = new javax.swing.JTextField();
        txtDays = new javax.swing.JTextField();
        txtInstructions = new javax.swing.JTextField();
        btnAddItem = new javax.swing.JButton();
        scrRx = new javax.swing.JScrollPane();
        tblRx = new javax.swing.JTable();
        btnRemoveItem = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        btnComplete = new javax.swing.JButton();

        setBackground(new java.awt.Color(242, 247, 246));

        lblVisit.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblVisit.setForeground(new java.awt.Color(107, 127, 124));
        lblVisit.setText("Patient in consultation");

        cmbVisit.setBackground(new java.awt.Color(255, 255, 255));
        cmbVisit.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbVisit.setForeground(new java.awt.Color(30, 43, 42));
        cmbVisit.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "No patient" }));
        cmbVisit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbVisitActionPerformed(evt);
            }
        });

        btnReload.setBackground(new java.awt.Color(230, 245, 242));
        btnReload.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnReload.setForeground(new java.awt.Color(11, 118, 108));
        btnReload.setText("Refresh");
        btnReload.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReloadActionPerformed(evt);
            }
        });

        lblVisitInfo.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblVisitInfo.setForeground(new java.awt.Color(107, 127, 124));
        lblVisitInfo.setText(" ");

        cardSummary.setBackground(new java.awt.Color(255, 255, 255));

        lblPatientName.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblPatientName.setForeground(new java.awt.Color(30, 43, 42));
        lblPatientName.setText("No patient selected");

        lblPatientMeta.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblPatientMeta.setForeground(new java.awt.Color(107, 127, 124));
        lblPatientMeta.setText(" ");

        lblPatientContact.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblPatientContact.setForeground(new java.awt.Color(107, 127, 124));
        lblPatientContact.setText(" ");

        lblHistoryTitle.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblHistoryTitle.setForeground(new java.awt.Color(30, 43, 42));
        lblHistoryTitle.setText("Previous visits");


        tblHistory.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Date", "Diagnosis", "Medication"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrHistory.setViewportView(tblHistory);

        javax.swing.GroupLayout cardSummaryLayout = new javax.swing.GroupLayout(cardSummary);
        cardSummary.setLayout(cardSummaryLayout);
        cardSummaryLayout.setHorizontalGroup(
            cardSummaryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardSummaryLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblPatientName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardSummaryLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblPatientMeta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardSummaryLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblPatientContact, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardSummaryLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblHistoryTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardSummaryLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(scrHistory, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(18, 18, 18))
        );
        cardSummaryLayout.setVerticalGroup(
            cardSummaryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardSummaryLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addGroup(cardSummaryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblPatientName, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(4, 4, 4)
                    .addGroup(cardSummaryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblPatientMeta, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardSummaryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblPatientContact, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(18, 18, 18)
                    .addGroup(cardSummaryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblHistoryTitle, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(8, 8, 8)
                    .addGroup(cardSummaryLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrHistory, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE))
                    .addGap(16, 16, 16))
        );

        cardForm.setBackground(new java.awt.Color(255, 255, 255));

        lblSymptoms.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblSymptoms.setForeground(new java.awt.Color(107, 127, 124));
        lblSymptoms.setText("Symptoms *");


        txtSymptoms.setColumns(20);
        txtSymptoms.setLineWrap(true);
        txtSymptoms.setRows(2);
        txtSymptoms.setWrapStyleWord(true);
        scrSymptoms.setViewportView(txtSymptoms);

        lblBp.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblBp.setForeground(new java.awt.Color(107, 127, 124));
        lblBp.setText("Blood pressure");

        lblPulse.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPulse.setForeground(new java.awt.Color(107, 127, 124));
        lblPulse.setText("Pulse (bpm)");

        lblTemp.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTemp.setForeground(new java.awt.Color(107, 127, 124));
        lblTemp.setText("Temperature (C)");

        lblTests.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTests.setForeground(new java.awt.Color(107, 127, 124));
        lblTests.setText("Tests requested");

        txtBp.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtBp.setForeground(new java.awt.Color(30, 43, 42));

        txtPulse.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtPulse.setForeground(new java.awt.Color(30, 43, 42));

        txtTemp.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTemp.setForeground(new java.awt.Color(30, 43, 42));

        txtTests.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtTests.setForeground(new java.awt.Color(30, 43, 42));

        lblDiagnosis.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDiagnosis.setForeground(new java.awt.Color(107, 127, 124));
        lblDiagnosis.setText("Diagnosis *");

        txtDiagnosis.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDiagnosis.setForeground(new java.awt.Color(30, 43, 42));

        lblNotes.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblNotes.setForeground(new java.awt.Color(107, 127, 124));
        lblNotes.setText("Doctor notes");


        txtNotes.setColumns(20);
        txtNotes.setLineWrap(true);
        txtNotes.setRows(2);
        txtNotes.setWrapStyleWord(true);
        scrNotes.setViewportView(txtNotes);

        lblRxTitle.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblRxTitle.setForeground(new java.awt.Color(30, 43, 42));
        lblRxTitle.setText("Prescription");

        lblRxSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblRxSub.setForeground(new java.awt.Color(107, 127, 124));
        lblRxSub.setText("optional - add one line per medication");

        lblMedication.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblMedication.setForeground(new java.awt.Color(107, 127, 124));
        lblMedication.setText("Medication");

        lblDosage.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDosage.setForeground(new java.awt.Color(107, 127, 124));
        lblDosage.setText("Dosage");

        lblFrequency.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblFrequency.setForeground(new java.awt.Color(107, 127, 124));
        lblFrequency.setText("Frequency");

        lblDays.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDays.setForeground(new java.awt.Color(107, 127, 124));
        lblDays.setText("Days");

        lblInstructions.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblInstructions.setForeground(new java.awt.Color(107, 127, 124));
        lblInstructions.setText("Instructions");

        cmbMedication.setBackground(new java.awt.Color(255, 255, 255));
        cmbMedication.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbMedication.setForeground(new java.awt.Color(30, 43, 42));
        cmbMedication.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Medication" }));

        txtDosage.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDosage.setForeground(new java.awt.Color(30, 43, 42));

        txtFrequency.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtFrequency.setForeground(new java.awt.Color(30, 43, 42));

        txtDays.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDays.setForeground(new java.awt.Color(30, 43, 42));

        txtInstructions.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtInstructions.setForeground(new java.awt.Color(30, 43, 42));

        btnAddItem.setBackground(new java.awt.Color(230, 245, 242));
        btnAddItem.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnAddItem.setForeground(new java.awt.Color(11, 118, 108));
        btnAddItem.setText("Add");
        btnAddItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddItemActionPerformed(evt);
            }
        });


        tblRx.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Medication", "Dosage", "Frequency", "Days", "Instructions"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrRx.setViewportView(tblRx);

        btnRemoveItem.setBackground(new java.awt.Color(230, 245, 242));
        btnRemoveItem.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnRemoveItem.setForeground(new java.awt.Color(11, 118, 108));
        btnRemoveItem.setText("Remove line");
        btnRemoveItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoveItemActionPerformed(evt);
            }
        });

        btnClear.setBackground(new java.awt.Color(230, 245, 242));
        btnClear.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnClear.setForeground(new java.awt.Color(11, 118, 108));
        btnClear.setText("Clear form");
        btnClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClearActionPerformed(evt);
            }
        });

        btnComplete.setBackground(new java.awt.Color(15, 148, 136));
        btnComplete.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnComplete.setForeground(new java.awt.Color(255, 255, 255));
        btnComplete.setText("Complete consultation");
        btnComplete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCompleteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout cardFormLayout = new javax.swing.GroupLayout(cardForm);
        cardForm.setLayout(cardFormLayout);
        cardFormLayout.setHorizontalGroup(
            cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(lblSymptoms, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(20, 20, 20))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(scrSymptoms, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(20, 20, 20))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(lblBp, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(12, 12, 12)
                    .addComponent(lblPulse, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(12, 12, 12)
                    .addComponent(lblTemp, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(12, 12, 12)
                    .addComponent(lblTests, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(20, 20, 20))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(txtBp, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(12, 12, 12)
                    .addComponent(txtPulse, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(12, 12, 12)
                    .addComponent(txtTemp, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(12, 12, 12)
                    .addComponent(txtTests, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                    .addGap(20, 20, 20))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(lblDiagnosis, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(20, 20, 20))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(txtDiagnosis, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                    .addGap(20, 20, 20))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(lblNotes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(20, 20, 20))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(scrNotes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(20, 20, 20))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(lblRxTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(10, 10, 10)
                    .addComponent(lblRxSub, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(lblMedication, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(lblDosage, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(lblFrequency, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(lblDays, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(lblInstructions, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(20, 20, 20))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(cmbMedication, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(txtDosage, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(txtFrequency, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(txtDays, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(txtInstructions, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE)
                    .addGap(8, 8, 8)
                    .addComponent(btnAddItem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, 20))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(scrRx, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(20, 20, 20))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(btnRemoveItem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(btnClear, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnComplete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, 20))
        );
        cardFormLayout.setVerticalGroup(
            cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFormLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblSymptoms, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrSymptoms, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblBp, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblPulse, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblTemp, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblTests, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(txtBp, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtPulse, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtTemp, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtTests, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblDiagnosis, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(txtDiagnosis, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblNotes, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrNotes, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(16, 16, 16)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblRxTitle, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblRxSub, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(8, 8, 8)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblMedication, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblDosage, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblFrequency, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblDays, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblInstructions, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(cmbMedication, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtDosage, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtFrequency, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtDays, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtInstructions, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnAddItem, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(8, 8, 8)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrRx, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE))
                    .addGap(12, 12, 12)
                    .addGroup(cardFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(btnRemoveItem, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnClear, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnComplete, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(16, 16, 16))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(lblVisit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(10, 10, 10)
                    .addComponent(cmbVisit, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnReload, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(lblVisitInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(28, 28, 28))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(cardSummary, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(16, 16, 16)
                    .addComponent(cardForm, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(28, 28, 28))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblVisit, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbVisit, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnReload, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblVisitInfo, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(14, 14, 14)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(cardSummary, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(cardForm, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmbVisitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbVisitActionPerformed
        if (!loading) {
            clearForm();
            showPatient();
        }
    }//GEN-LAST:event_cmbVisitActionPerformed

    private void btnReloadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReloadActionPerformed
        refresh();
    }//GEN-LAST:event_btnReloadActionPerformed

    private void btnAddItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddItemActionPerformed
        Ui.run(this, () -> {
            if (cmbMedication.getSelectedIndex() < 0) {
                throw new IllegalArgumentException("Add medication to the pharmacy inventory first.");
            }
            Medication m = medications.get(cmbMedication.getSelectedIndex());
            int days = Formats.parseInt(txtDays.getText(), "Days");
            if (txtDosage.getText().isBlank() || txtFrequency.getText().isBlank()) {
                throw new IllegalArgumentException("Enter the dosage and frequency.");
            }
            if (days <= 0 || days > 365) {
                throw new IllegalArgumentException("Days must be between 1 and 365.");
            }
            for (PrescriptionItem it : items) {
                if (it.getMedicationId().equals(m.getId())) {
                    throw new IllegalArgumentException(m.getName() + " is already on this prescription.");
                }
            }
            PrescriptionItem item = new PrescriptionItem(m.getId(), txtDosage.getText().trim(),
                    txtFrequency.getText().trim(), days, txtInstructions.getText().trim());
            items.add(item);
            ((DefaultTableModel) tblRx.getModel()).addRow(new Object[]{m.getName(), item.getDosage(),
                item.getFrequency(), days, item.getInstructions()});
            txtDosage.setText("");
            txtFrequency.setText("");
            txtDays.setText("");
            txtInstructions.setText("");
        });
    }//GEN-LAST:event_btnAddItemActionPerformed

    private void btnRemoveItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoveItemActionPerformed
        int row = tblRx.getSelectedRow();
        if (row < 0) {
            Ui.warn(this, "Select a prescription line to remove.");
            return;
        }
        int model = tblRx.convertRowIndexToModel(row);
        items.remove(model);
        ((DefaultTableModel) tblRx.getModel()).removeRow(model);
    }//GEN-LAST:event_btnRemoveItemActionPerformed

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        if (Ui.confirm(this, "Clear everything typed for this consultation?")) {
            clearForm();
        }
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnCompleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCompleteActionPerformed
        QueueEntry e = current();
        if (e == null) {
            Ui.warn(this, "There is no consultation in progress.");
            return;
        }
        if (!Ui.confirm(this, "Save the consultation" + (items.isEmpty() ? "" : " and prescription")
                + " and finish this visit?")) {
            return;
        }
        boolean ok = Ui.run(this, () -> {
            session.require("complete consultations", UserRole.DOCTOR);
            String vitals = vitalSigns();
            String notes = txtNotes.getText().trim();
            if (!txtTests.getText().isBlank()) {
                notes = (notes.isEmpty() ? "" : notes + "\n") + "Tests requested: " + txtTests.getText().trim();
            }
            // If an earlier attempt saved the consultation but then failed, reuse it instead of failing again.
            Consultation c = new Directory().consultationOfAppointment(e.getAppointmentId());
            if (c == null) {
                c = Services.facade().recordConsultation(e.getAppointmentId(), txtSymptoms.getText(), vitals,
                        txtDiagnosis.getText(), notes);
            }
            if (!items.isEmpty()) {
                Services.pharmacy().createPrescription(c.getId(), new ArrayList<>(items));
                items.clear();
            }
            if (!Services.facade().finishConsultation(e.getId())) {
                throw new IllegalStateException("The consultation was saved, but the visit could not be closed. "
                        + "It may already be completed in another window.");
            }
        });
        if (ok) {
            clearForm();
            refresh();
            Ui.success(this, "Consultation completed and saved.");
        }
    }//GEN-LAST:event_btnCompleteActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddItem;
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnComplete;
    private javax.swing.JButton btnReload;
    private javax.swing.JButton btnRemoveItem;
    private javax.swing.JPanel cardForm;
    private javax.swing.JPanel cardSummary;
    private javax.swing.JComboBox<String> cmbMedication;
    private javax.swing.JComboBox<String> cmbVisit;
    private javax.swing.JLabel lblBp;
    private javax.swing.JLabel lblDays;
    private javax.swing.JLabel lblDiagnosis;
    private javax.swing.JLabel lblDosage;
    private javax.swing.JLabel lblFrequency;
    private javax.swing.JLabel lblHistoryTitle;
    private javax.swing.JLabel lblInstructions;
    private javax.swing.JLabel lblMedication;
    private javax.swing.JLabel lblNotes;
    private javax.swing.JLabel lblPatientContact;
    private javax.swing.JLabel lblPatientMeta;
    private javax.swing.JLabel lblPatientName;
    private javax.swing.JLabel lblPulse;
    private javax.swing.JLabel lblRxSub;
    private javax.swing.JLabel lblRxTitle;
    private javax.swing.JLabel lblSymptoms;
    private javax.swing.JLabel lblTemp;
    private javax.swing.JLabel lblTests;
    private javax.swing.JLabel lblVisit;
    private javax.swing.JLabel lblVisitInfo;
    private javax.swing.JScrollPane scrHistory;
    private javax.swing.JScrollPane scrNotes;
    private javax.swing.JScrollPane scrRx;
    private javax.swing.JScrollPane scrSymptoms;
    private javax.swing.JTable tblHistory;
    private javax.swing.JTable tblRx;
    private javax.swing.JTextField txtBp;
    private javax.swing.JTextField txtDays;
    private javax.swing.JTextField txtDiagnosis;
    private javax.swing.JTextField txtDosage;
    private javax.swing.JTextField txtFrequency;
    private javax.swing.JTextField txtInstructions;
    private javax.swing.JTextArea txtNotes;
    private javax.swing.JTextField txtPulse;
    private javax.swing.JTextArea txtSymptoms;
    private javax.swing.JTextField txtTemp;
    private javax.swing.JTextField txtTests;
    // End of variables declaration//GEN-END:variables
}
