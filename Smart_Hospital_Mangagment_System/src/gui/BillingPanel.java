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
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import model.Appointment;
import model.AppointmentStatus;
import model.Doctor;
import model.Invoice;
import model.InvoiceStatus;
import model.UserRole;
import service.BillingService;

/** Accountant screen: invoices for completed visits, discounts, and full or partial payments. */
public class BillingPanel extends javax.swing.JPanel implements Refreshable {

    private final Session session;
    private final List<Appointment> billable = new ArrayList<>();
    private boolean loading;

    public BillingPanel(Session session) {
        this.session = session;
        initComponents();
        Theme.apply(this);
        Tables.widths(tblInvoices, 100, 80, 150, 90, 90, 90, 125);
        txtDiscount.setText("0");
        txtExtra.setText("0");
        txtMedCharges.setText("0");
    }

    @Override
    public void refresh() {
        loading = true;
        Directory dir = new Directory();
        String filter = cmbStatus.getSelectedItem() == null ? "All" : cmbStatus.getSelectedItem().toString();
        List<Object[]> rows = new ArrayList<>();
        double outstanding = 0, collected = 0, today = 0;
        int open = 0;
        for (Invoice i : dir.invoices()) {
            outstanding += i.getRemainingBalance();
            collected += i.getAmountPaid();
            open += i.getStatus() == InvoiceStatus.PAID ? 0 : 1;
            today += LocalDate.now().equals(i.getIssueDate()) ? i.getTotalAmount() : 0;
            if (!"All".equals(filter) && !i.getStatus().name().equals(filter)) {
                continue;
            }
            Appointment a = dir.appointment(i.getAppointmentId());
            rows.add(new Object[]{i.getId(), Formats.DAY.format(i.getIssueDate()), dir.patientName(i.getPatientId()),
                Formats.money(i.getTotalAmount()),
                Formats.money(i.getAmountPaid()), Formats.money(i.getRemainingBalance()), i.getStatus().name()});
        }
        Tables.fill(tblInvoices, rows);
        lblOutstandingValue.setText(Formats.money(outstanding));
        lblCollectedValue.setText(Formats.money(collected));
        lblUnpaidValue.setText(String.valueOf(open));
        lblInvoicedValue.setText(Formats.money(today));
        lblOutstandingNote.setText("still to be paid");
        lblCollectedNote.setText("all payments received");
        lblUnpaidNote.setText("unpaid or partly paid");
        lblInvoicedNote.setText(Formats.date(LocalDate.now()));
        // completed visits that have no invoice yet
        billable.clear();
        cmbVisit.removeAllItems();
        for (Appointment a : dir.appointments()) {
            if (a.getStatus() == AppointmentStatus.COMPLETED && dir.invoiceOfAppointment(a.getId()) == null) {
                billable.add(a);
                cmbVisit.addItem(Formats.date(a.getDateTime().toLocalDate()) + "  " + dir.patientName(a.getPatientId())
                        + "  -  " + dir.doctorName(a.getDoctorId()));
            }
        }
        btnCreateInvoice.setEnabled(!billable.isEmpty());
        lblNewSub.setText(billable.isEmpty() ? "No completed visits are waiting for an invoice"
                : billable.size() + " completed visit(s) without an invoice");
        loading = false;
        visitChanged();
        selectionChanged();
    }

    private void visitChanged() {
        int i = cmbVisit.getSelectedIndex();
        if (i < 0) {
            txtFee.setText("");
            lblTotal.setText(Formats.money(0));
            return;
        }
        Doctor d = new Directory().doctor(billable.get(i).getDoctorId());
        txtFee.setText(d == null ? "0" : String.valueOf(d.getConsultationFee()));
        calculate();
    }

    private double calculate() {
        double total = Services.billing().calculateTotal(Formats.parseMoney(txtFee.getText(), "Consultation fee"),
                Formats.parseMoney(txtExtra.getText(), "Other services"),
                Formats.parseMoney(txtMedCharges.getText(), "Medication charges"),
                Formats.parseMoney(txtDiscount.getText(), "Discount"));
        lblTotal.setText(Formats.money(total));
        return total;
    }

    private void selectionChanged() {
        String id = Tables.selected(tblInvoices, 0);
        Invoice inv = id == null ? null : Services.billing().findInvoiceById(id);
        btnPay.setEnabled(inv != null && inv.getStatus() != InvoiceStatus.PAID);
        btnPayFull.setEnabled(btnPay.isEnabled());
        if (inv == null) {
            lblPayInvoice.setText("Select an invoice in the table");
            lblPayBalance.setText(" ");
        } else {
            Appointment a = new Directory().appointment(inv.getAppointmentId());
            lblPayInvoice.setText(inv.getId() + "  -  " + Tables.selected(tblInvoices, 2)
                    + (a == null ? "" : ", visit " + Formats.date(a.getDateTime().toLocalDate())));
            lblPayBalance.setText("Paid " + Formats.money(inv.getAmountPaid()) + " of " + Formats.money(inv.getTotalAmount())
                    + "   |   Remaining " + Formats.money(inv.getRemainingBalance()));
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cardOutstanding = new javax.swing.JPanel();
        lblOutstandingCaption = new javax.swing.JLabel();
        lblOutstandingValue = new javax.swing.JLabel();
        lblOutstandingNote = new javax.swing.JLabel();
        cardCollected = new javax.swing.JPanel();
        lblCollectedCaption = new javax.swing.JLabel();
        lblCollectedValue = new javax.swing.JLabel();
        lblCollectedNote = new javax.swing.JLabel();
        cardUnpaid = new javax.swing.JPanel();
        lblUnpaidCaption = new javax.swing.JLabel();
        lblUnpaidValue = new javax.swing.JLabel();
        lblUnpaidNote = new javax.swing.JLabel();
        cardInvoiced = new javax.swing.JPanel();
        lblInvoicedCaption = new javax.swing.JLabel();
        lblInvoicedValue = new javax.swing.JLabel();
        lblInvoicedNote = new javax.swing.JLabel();
        cardInvoices = new javax.swing.JPanel();
        lblInvoicesTitle = new javax.swing.JLabel();
        lblShow = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<String>();
        scrInvoices = new javax.swing.JScrollPane();
        tblInvoices = new javax.swing.JTable();
        pnlRight = new javax.swing.JPanel();
        cardNewInvoice = new javax.swing.JPanel();
        lblNewTitle = new javax.swing.JLabel();
        lblNewSub = new javax.swing.JLabel();
        lblVisit = new javax.swing.JLabel();
        cmbVisit = new javax.swing.JComboBox<String>();
        lblFee = new javax.swing.JLabel();
        lblExtra = new javax.swing.JLabel();
        txtFee = new javax.swing.JTextField();
        txtExtra = new javax.swing.JTextField();
        lblMedCharges = new javax.swing.JLabel();
        lblDiscount = new javax.swing.JLabel();
        txtMedCharges = new javax.swing.JTextField();
        txtDiscount = new javax.swing.JTextField();
        lblTotalCaption = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        btnCalculate = new javax.swing.JButton();
        btnCreateInvoice = new javax.swing.JButton();
        cardPayment = new javax.swing.JPanel();
        lblPayTitle = new javax.swing.JLabel();
        lblPayInvoice = new javax.swing.JLabel();
        lblPayBalance = new javax.swing.JLabel();
        txtPayAmount = new javax.swing.JTextField();
        btnPay = new javax.swing.JButton();
        btnPayFull = new javax.swing.JButton();

        setBackground(new java.awt.Color(242, 247, 246));

        cardOutstanding.setBackground(new java.awt.Color(255, 255, 255));

        lblOutstandingCaption.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblOutstandingCaption.setForeground(new java.awt.Color(107, 127, 124));
        lblOutstandingCaption.setText("OUTSTANDING BALANCE");

        lblOutstandingValue.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblOutstandingValue.setForeground(new java.awt.Color(30, 43, 42));
        lblOutstandingValue.setText("0");

        lblOutstandingNote.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblOutstandingNote.setForeground(new java.awt.Color(107, 127, 124));
        lblOutstandingNote.setText(" ");

        javax.swing.GroupLayout cardOutstandingLayout = new javax.swing.GroupLayout(cardOutstanding);
        cardOutstanding.setLayout(cardOutstandingLayout);
        cardOutstandingLayout.setHorizontalGroup(
            cardOutstandingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardOutstandingLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblOutstandingCaption, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardOutstandingLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblOutstandingValue, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardOutstandingLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblOutstandingNote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
        );
        cardOutstandingLayout.setVerticalGroup(
            cardOutstandingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardOutstandingLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(cardOutstandingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblOutstandingCaption, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(4, 4, 4)
                    .addGroup(cardOutstandingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblOutstandingValue, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardOutstandingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblOutstandingNote, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(14, 14, Short.MAX_VALUE))
        );

        cardCollected.setBackground(new java.awt.Color(255, 255, 255));

        lblCollectedCaption.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCollectedCaption.setForeground(new java.awt.Color(107, 127, 124));
        lblCollectedCaption.setText("COLLECTED");

        lblCollectedValue.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblCollectedValue.setForeground(new java.awt.Color(30, 43, 42));
        lblCollectedValue.setText("0");

        lblCollectedNote.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblCollectedNote.setForeground(new java.awt.Color(107, 127, 124));
        lblCollectedNote.setText(" ");

        javax.swing.GroupLayout cardCollectedLayout = new javax.swing.GroupLayout(cardCollected);
        cardCollected.setLayout(cardCollectedLayout);
        cardCollectedLayout.setHorizontalGroup(
            cardCollectedLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardCollectedLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblCollectedCaption, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardCollectedLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblCollectedValue, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardCollectedLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblCollectedNote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
        );
        cardCollectedLayout.setVerticalGroup(
            cardCollectedLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardCollectedLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(cardCollectedLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblCollectedCaption, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(4, 4, 4)
                    .addGroup(cardCollectedLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblCollectedValue, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardCollectedLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblCollectedNote, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(14, 14, Short.MAX_VALUE))
        );

        cardUnpaid.setBackground(new java.awt.Color(255, 255, 255));

        lblUnpaidCaption.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblUnpaidCaption.setForeground(new java.awt.Color(107, 127, 124));
        lblUnpaidCaption.setText("OPEN INVOICES");

        lblUnpaidValue.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblUnpaidValue.setForeground(new java.awt.Color(30, 43, 42));
        lblUnpaidValue.setText("0");

        lblUnpaidNote.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblUnpaidNote.setForeground(new java.awt.Color(107, 127, 124));
        lblUnpaidNote.setText(" ");

        javax.swing.GroupLayout cardUnpaidLayout = new javax.swing.GroupLayout(cardUnpaid);
        cardUnpaid.setLayout(cardUnpaidLayout);
        cardUnpaidLayout.setHorizontalGroup(
            cardUnpaidLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardUnpaidLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblUnpaidCaption, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardUnpaidLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblUnpaidValue, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardUnpaidLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblUnpaidNote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
        );
        cardUnpaidLayout.setVerticalGroup(
            cardUnpaidLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardUnpaidLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(cardUnpaidLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblUnpaidCaption, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(4, 4, 4)
                    .addGroup(cardUnpaidLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblUnpaidValue, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardUnpaidLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblUnpaidNote, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(14, 14, Short.MAX_VALUE))
        );

        cardInvoiced.setBackground(new java.awt.Color(255, 255, 255));

        lblInvoicedCaption.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblInvoicedCaption.setForeground(new java.awt.Color(107, 127, 124));
        lblInvoicedCaption.setText("INVOICED TODAY");

        lblInvoicedValue.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblInvoicedValue.setForeground(new java.awt.Color(30, 43, 42));
        lblInvoicedValue.setText("0");

        lblInvoicedNote.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblInvoicedNote.setForeground(new java.awt.Color(107, 127, 124));
        lblInvoicedNote.setText(" ");

        javax.swing.GroupLayout cardInvoicedLayout = new javax.swing.GroupLayout(cardInvoiced);
        cardInvoiced.setLayout(cardInvoicedLayout);
        cardInvoicedLayout.setHorizontalGroup(
            cardInvoicedLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardInvoicedLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblInvoicedCaption, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardInvoicedLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblInvoicedValue, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardInvoicedLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblInvoicedNote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
        );
        cardInvoicedLayout.setVerticalGroup(
            cardInvoicedLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardInvoicedLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(cardInvoicedLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblInvoicedCaption, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(4, 4, 4)
                    .addGroup(cardInvoicedLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblInvoicedValue, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardInvoicedLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblInvoicedNote, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(14, 14, Short.MAX_VALUE))
        );

        cardInvoices.setBackground(new java.awt.Color(255, 255, 255));

        lblInvoicesTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblInvoicesTitle.setForeground(new java.awt.Color(30, 43, 42));
        lblInvoicesTitle.setText("Invoices");

        lblShow.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblShow.setForeground(new java.awt.Color(107, 127, 124));
        lblShow.setText("Show");

        cmbStatus.setBackground(new java.awt.Color(255, 255, 255));
        cmbStatus.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbStatus.setForeground(new java.awt.Color(30, 43, 42));
        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "UNPAID", "PARTIALLY_PAID", "PAID" }));
        cmbStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbStatusActionPerformed(evt);
            }
        });


        tblInvoices.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Invoice", "Date", "Patient", "Total", "Paid", "Balance", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblInvoices.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblInvoicesMouseClicked(evt);
            }
        });
        scrInvoices.setViewportView(tblInvoices);

        javax.swing.GroupLayout cardInvoicesLayout = new javax.swing.GroupLayout(cardInvoices);
        cardInvoices.setLayout(cardInvoicesLayout);
        cardInvoicesLayout.setHorizontalGroup(
            cardInvoicesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardInvoicesLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblInvoicesTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(lblShow, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardInvoicesLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(scrInvoices, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(18, 18, 18))
        );
        cardInvoicesLayout.setVerticalGroup(
            cardInvoicesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardInvoicesLayout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addGroup(cardInvoicesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblInvoicesTitle, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblShow, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbStatus, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(cardInvoicesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrInvoices, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE))
                    .addGap(12, 12, 12))
        );

        pnlRight.setBackground(new java.awt.Color(242, 247, 246));

        cardNewInvoice.setBackground(new java.awt.Color(255, 255, 255));

        lblNewTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblNewTitle.setForeground(new java.awt.Color(30, 43, 42));
        lblNewTitle.setText("New invoice");

        lblNewSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblNewSub.setForeground(new java.awt.Color(107, 127, 124));
        lblNewSub.setText("For a completed visit without an invoice");

        lblVisit.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblVisit.setForeground(new java.awt.Color(107, 127, 124));
        lblVisit.setText("Completed visit");

        cmbVisit.setBackground(new java.awt.Color(255, 255, 255));
        cmbVisit.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbVisit.setForeground(new java.awt.Color(30, 43, 42));
        cmbVisit.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Visit" }));
        cmbVisit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbVisitActionPerformed(evt);
            }
        });

        lblFee.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblFee.setForeground(new java.awt.Color(107, 127, 124));
        lblFee.setText("Consultation fee");

        lblExtra.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblExtra.setForeground(new java.awt.Color(107, 127, 124));
        lblExtra.setText("Other services");

        txtFee.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtFee.setForeground(new java.awt.Color(30, 43, 42));
        txtFee.setEditable(false);

        txtExtra.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtExtra.setForeground(new java.awt.Color(30, 43, 42));

        lblMedCharges.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblMedCharges.setForeground(new java.awt.Color(107, 127, 124));
        lblMedCharges.setText("Medication charges");

        lblDiscount.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDiscount.setForeground(new java.awt.Color(107, 127, 124));
        lblDiscount.setText("Discount %");

        txtMedCharges.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtMedCharges.setForeground(new java.awt.Color(30, 43, 42));

        txtDiscount.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDiscount.setForeground(new java.awt.Color(30, 43, 42));

        lblTotalCaption.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblTotalCaption.setForeground(new java.awt.Color(107, 127, 124));
        lblTotalCaption.setText("Total");

        lblTotal.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblTotal.setForeground(new java.awt.Color(11, 118, 108));
        lblTotal.setText("EGP 0.00");

        btnCalculate.setBackground(new java.awt.Color(230, 245, 242));
        btnCalculate.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCalculate.setForeground(new java.awt.Color(11, 118, 108));
        btnCalculate.setText("Calculate");
        btnCalculate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCalculateActionPerformed(evt);
            }
        });

        btnCreateInvoice.setBackground(new java.awt.Color(15, 148, 136));
        btnCreateInvoice.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCreateInvoice.setForeground(new java.awt.Color(255, 255, 255));
        btnCreateInvoice.setText("Create invoice");
        btnCreateInvoice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCreateInvoiceActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout cardNewInvoiceLayout = new javax.swing.GroupLayout(cardNewInvoice);
        cardNewInvoice.setLayout(cardNewInvoiceLayout);
        cardNewInvoiceLayout.setHorizontalGroup(
            cardNewInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewInvoiceLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblNewTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewInvoiceLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblNewSub, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewInvoiceLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblVisit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewInvoiceLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(cmbVisit, javax.swing.GroupLayout.PREFERRED_SIZE, 276, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewInvoiceLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblFee, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(12, 12, 12)
                    .addComponent(lblExtra, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewInvoiceLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(txtFee, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(12, 12, 12)
                    .addComponent(txtExtra, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewInvoiceLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblMedCharges, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(12, 12, 12)
                    .addComponent(lblDiscount, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewInvoiceLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(txtMedCharges, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(12, 12, 12)
                    .addComponent(txtDiscount, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewInvoiceLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblTotalCaption, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(lblTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewInvoiceLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(btnCalculate, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(12, 12, 12)
                    .addComponent(btnCreateInvoice, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
        );
        cardNewInvoiceLayout.setVerticalGroup(
            cardNewInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewInvoiceLayout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addGroup(cardNewInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblNewTitle, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardNewInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblNewSub, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(cardNewInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblVisit, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardNewInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(cmbVisit, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(cardNewInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblFee, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblExtra, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardNewInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(txtFee, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtExtra, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(cardNewInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblMedCharges, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblDiscount, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardNewInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(txtMedCharges, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtDiscount, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(cardNewInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblTotalCaption, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblTotal, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(cardNewInvoiceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(btnCalculate, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnCreateInvoice, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(16, 16, Short.MAX_VALUE))
        );

        cardPayment.setBackground(new java.awt.Color(255, 255, 255));

        lblPayTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblPayTitle.setForeground(new java.awt.Color(30, 43, 42));
        lblPayTitle.setText("Record payment");

        lblPayInvoice.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblPayInvoice.setForeground(new java.awt.Color(107, 127, 124));
        lblPayInvoice.setText("Select an invoice in the table");

        lblPayBalance.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblPayBalance.setForeground(new java.awt.Color(30, 43, 42));
        lblPayBalance.setText(" ");

        txtPayAmount.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtPayAmount.setForeground(new java.awt.Color(30, 43, 42));

        btnPay.setBackground(new java.awt.Color(15, 148, 136));
        btnPay.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnPay.setForeground(new java.awt.Color(255, 255, 255));
        btnPay.setText("Pay");
        btnPay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPayActionPerformed(evt);
            }
        });

        btnPayFull.setBackground(new java.awt.Color(230, 245, 242));
        btnPayFull.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnPayFull.setForeground(new java.awt.Color(11, 118, 108));
        btnPayFull.setText("Fill remaining balance");
        btnPayFull.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPayFullActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout cardPaymentLayout = new javax.swing.GroupLayout(cardPayment);
        cardPayment.setLayout(cardPaymentLayout);
        cardPaymentLayout.setHorizontalGroup(
            cardPaymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardPaymentLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblPayTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardPaymentLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblPayInvoice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardPaymentLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblPayBalance, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardPaymentLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(txtPayAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(12, 12, 12)
                    .addComponent(btnPay, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardPaymentLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(btnPayFull, javax.swing.GroupLayout.PREFERRED_SIZE, 276, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
        );
        cardPaymentLayout.setVerticalGroup(
            cardPaymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardPaymentLayout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addGroup(cardPaymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblPayTitle, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardPaymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblPayInvoice, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(4, 4, 4)
                    .addGroup(cardPaymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblPayBalance, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(cardPaymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(txtPayAmount, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnPay, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(8, 8, 8)
                    .addGroup(cardPaymentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(btnPayFull, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(16, 16, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnlRightLayout = new javax.swing.GroupLayout(pnlRight);
        pnlRight.setLayout(pnlRightLayout);
        pnlRightLayout.setHorizontalGroup(
            pnlRightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlRightLayout.createSequentialGroup()
                    .addGap(0, 0, 0)
                    .addComponent(cardNewInvoice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlRightLayout.createSequentialGroup()
                    .addGap(0, 0, 0)
                    .addComponent(cardPayment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE))
        );
        pnlRightLayout.setVerticalGroup(
            pnlRightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlRightLayout.createSequentialGroup()
                    .addGap(0, 0, 0)
                    .addGroup(pnlRightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(cardNewInvoice, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(16, 16, 16)
                    .addGroup(pnlRightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(cardPayment, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(cardOutstanding, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16)
                    .addComponent(cardCollected, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16)
                    .addComponent(cardUnpaid, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16)
                    .addComponent(cardInvoiced, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(28, 28, 28))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(cardInvoices, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16)
                    .addComponent(pnlRight, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(28, 28, 28))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(cardOutstanding, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cardCollected, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cardUnpaid, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cardInvoiced, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(16, 16, 16)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(cardInvoices, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(pnlRight, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmbStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbStatusActionPerformed
        if (!loading) {
            refresh();
        }
    }//GEN-LAST:event_cmbStatusActionPerformed

    private void cmbVisitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbVisitActionPerformed
        if (!loading) {
            Ui.run(this, this::visitChanged);
        }
    }//GEN-LAST:event_cmbVisitActionPerformed

    private void btnCalculateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalculateActionPerformed
        Ui.run(this, this::calculate);
    }//GEN-LAST:event_btnCalculateActionPerformed

    private void btnCreateInvoiceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateInvoiceActionPerformed
        int i = cmbVisit.getSelectedIndex();
        if (i < 0) {
            Ui.warn(this, "There is no completed visit to invoice.");
            return;
        }
        Appointment a = billable.get(i);
        Invoice[] made = new Invoice[1];
        if (Ui.run(this, () -> {
            session.require("create invoices", UserRole.ACCOUNTANT, UserRole.ADMINISTRATOR);
            made[0] = Services.billing().createInvoice(a.getPatientId(), a.getId(), calculate());
        })) {
            txtExtra.setText("0");
            txtMedCharges.setText("0");
            txtDiscount.setText("0");
            refresh();
            Ui.success(this, "Invoice " + made[0].getId() + " created for " + Formats.money(made[0].getTotalAmount()) + ".");
        }
    }//GEN-LAST:event_btnCreateInvoiceActionPerformed

    private void tblInvoicesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblInvoicesMouseClicked
        selectionChanged();
    }//GEN-LAST:event_tblInvoicesMouseClicked

    private void btnPayFullActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPayFullActionPerformed
        String id = Tables.selected(tblInvoices, 0);
        Invoice inv = id == null ? null : Services.billing().findInvoiceById(id);
        if (inv != null) {
            txtPayAmount.setText(String.format(java.util.Locale.US, "%.2f", inv.getRemainingBalance()));
        }
    }//GEN-LAST:event_btnPayFullActionPerformed

    private void btnPayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPayActionPerformed
        String id = Tables.selected(tblInvoices, 0);
        if (id == null) {
            Ui.warn(this, "Select an invoice first.");
            return;
        }
        if (Ui.run(this, () -> {
            session.require("record payments", UserRole.ACCOUNTANT, UserRole.ADMINISTRATOR);
            double amount = Formats.parseMoney(txtPayAmount.getText(), "Payment");
            BillingService billing = Services.billing();
            if (!billing.recordPayment(id, amount)) {
                throw new IllegalArgumentException("This invoice no longer exists.");
            }
        })) {
            Ui.success(this, "Payment of " + Formats.money(Formats.parseMoney(txtPayAmount.getText(), "Payment")) + " recorded.");
            txtPayAmount.setText("");
            refresh();
            for (int r = 0; r < tblInvoices.getRowCount(); r++) {
                if (id.equals(tblInvoices.getValueAt(r, 0))) {
                    tblInvoices.setRowSelectionInterval(r, r);
                }
            }
            selectionChanged();
        }
    }//GEN-LAST:event_btnPayActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCalculate;
    private javax.swing.JButton btnCreateInvoice;
    private javax.swing.JButton btnPay;
    private javax.swing.JButton btnPayFull;
    private javax.swing.JPanel cardCollected;
    private javax.swing.JPanel cardInvoiced;
    private javax.swing.JPanel cardInvoices;
    private javax.swing.JPanel cardNewInvoice;
    private javax.swing.JPanel cardOutstanding;
    private javax.swing.JPanel cardPayment;
    private javax.swing.JPanel cardUnpaid;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JComboBox<String> cmbVisit;
    private javax.swing.JLabel lblCollectedCaption;
    private javax.swing.JLabel lblCollectedNote;
    private javax.swing.JLabel lblCollectedValue;
    private javax.swing.JLabel lblDiscount;
    private javax.swing.JLabel lblExtra;
    private javax.swing.JLabel lblFee;
    private javax.swing.JLabel lblInvoicedCaption;
    private javax.swing.JLabel lblInvoicedNote;
    private javax.swing.JLabel lblInvoicedValue;
    private javax.swing.JLabel lblInvoicesTitle;
    private javax.swing.JLabel lblMedCharges;
    private javax.swing.JLabel lblNewSub;
    private javax.swing.JLabel lblNewTitle;
    private javax.swing.JLabel lblOutstandingCaption;
    private javax.swing.JLabel lblOutstandingNote;
    private javax.swing.JLabel lblOutstandingValue;
    private javax.swing.JLabel lblPayBalance;
    private javax.swing.JLabel lblPayInvoice;
    private javax.swing.JLabel lblPayTitle;
    private javax.swing.JLabel lblShow;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblTotalCaption;
    private javax.swing.JLabel lblUnpaidCaption;
    private javax.swing.JLabel lblUnpaidNote;
    private javax.swing.JLabel lblUnpaidValue;
    private javax.swing.JLabel lblVisit;
    private javax.swing.JPanel pnlRight;
    private javax.swing.JScrollPane scrInvoices;
    private javax.swing.JTable tblInvoices;
    private javax.swing.JTextField txtDiscount;
    private javax.swing.JTextField txtExtra;
    private javax.swing.JTextField txtFee;
    private javax.swing.JTextField txtMedCharges;
    private javax.swing.JTextField txtPayAmount;
    // End of variables declaration//GEN-END:variables
}
