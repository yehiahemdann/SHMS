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
import gui.support.Words;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import model.Appointment;
import model.AppointmentStatus;
import model.Doctor;
import model.Invoice;
import model.InvoiceStatus;
import model.Medication;
import service.ReportAccess;

/**
 * Reports for one day. All numbers come through ReportServiceProxy, so each
 * section only shows what the signed-in role is allowed to see.
 */
public class ReportsPanel extends javax.swing.JPanel implements Refreshable {

    private final Session session;
    private LocalDate day = LocalDate.now();

    public ReportsPanel(Session session) {
        this.session = session;
        initComponents();
        Theme.apply(this);
        Tables.widths(tblDoctorDay, 150, 130, 70, 80, 110);
        lblRole.setText("Sections are limited to what the " + Words.role(session.getRole()) + " role may see");
    }

    @Override
    public void refresh() {
        txtReportDate.setText(Formats.date(day));
        ReportAccess reports = Services.reports(session);
        Directory dir = new Directory();
        String dayText = Formats.DAY.format(day);
        // appointments by status
        List<Object[]> status = new ArrayList<>();
        List<Object[]> doctors = new ArrayList<>();
        try {
            List<Appointment> onDay = reports.getAppointmentsOn(day);
            for (AppointmentStatus s : AppointmentStatus.values()) {
                int n = 0;
                for (Appointment a : onDay) {
                    n += a.getStatus() == s ? 1 : 0;
                }
                status.add(new Object[]{s.name(), n, reports.getAppointmentCountByStatus(s)});
            }
            for (Doctor d : dir.doctors()) {
                List<Appointment> mine = reports.getAppointmentsForDoctorOn(d.getId(), day);
                int done = 0;
                for (Appointment a : mine) {
                    done += a.getStatus() == AppointmentStatus.COMPLETED ? 1 : 0;
                }
                doctors.add(new Object[]{"Dr. " + d.getName(), d.getDepartment(), mine.size(), done,
                    d.isActive() ? Formats.time(d.getWorkStart()) + " - " + Formats.time(d.getWorkEnd()) : "inactive"});
            }
            lblStatusSub.setText(onDay.size() + " appointments on " + dayText);
            lblDoctorDaySub.setText(dayText);
        } catch (SecurityException e) {
            lblStatusSub.setText(e.getMessage());
            lblDoctorDaySub.setText(e.getMessage());
        }
        Tables.fill(tblStatus, status);
        Tables.fill(tblDoctorDay, doctors);
        // billing
        List<Object[]> finance = new ArrayList<>();
        try {
            double collected = reports.getRevenueCollected();
            double billedDay = 0, outstanding = 0;
            int unpaid = 0, partial = 0, paid = 0;
            for (Invoice i : dir.invoices()) {
                billedDay += day.equals(i.getIssueDate()) ? i.getTotalAmount() : 0;
                outstanding += i.getRemainingBalance();
                unpaid += i.getStatus() == InvoiceStatus.UNPAID ? 1 : 0;
                partial += i.getStatus() == InvoiceStatus.PARTIALLY_PAID ? 1 : 0;
                paid += i.getStatus() == InvoiceStatus.PAID ? 1 : 0;
            }
            finance.add(new Object[]{"Invoiced on " + dayText, Formats.money(billedDay)});
            finance.add(new Object[]{"Revenue collected (all time)", Formats.money(collected)});
            finance.add(new Object[]{"Outstanding balance", Formats.money(outstanding)});
            finance.add(new Object[]{"Unpaid invoices", unpaid});
            finance.add(new Object[]{"Partially paid invoices", partial});
            finance.add(new Object[]{"Paid invoices", paid});
            lblFinanceSub.setText(dir.invoices().size() + " invoices in total");
        } catch (SecurityException e) {
            lblFinanceSub.setText(e.getMessage());
        }
        Tables.fill(tblFinance, finance);
        // stock
        List<Object[]> low = new ArrayList<>();
        try {
            for (Medication m : reports.getLowStockMedications()) {
                low.add(new Object[]{m.getName(), m.getQuantityInStock(), m.getReorderThreshold()});
            }
            lblLowStockSub.setText(low.isEmpty() ? "Every medication is above its reorder level" : low.size() + " need reordering");
        } catch (SecurityException e) {
            lblLowStockSub.setText(e.getMessage());
        }
        Tables.fill(tblLowStock, low);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblReportDate = new javax.swing.JLabel();
        btnPrev = new javax.swing.JButton();
        txtReportDate = new javax.swing.JTextField();
        btnNext = new javax.swing.JButton();
        btnRun = new javax.swing.JButton();
        lblRole = new javax.swing.JLabel();
        cardStatus = new javax.swing.JPanel();
        lblStatusTitle = new javax.swing.JLabel();
        lblStatusSub = new javax.swing.JLabel();
        scrStatus = new javax.swing.JScrollPane();
        tblStatus = new javax.swing.JTable();
        cardDoctorDay = new javax.swing.JPanel();
        lblDoctorDayTitle = new javax.swing.JLabel();
        lblDoctorDaySub = new javax.swing.JLabel();
        scrDoctorDay = new javax.swing.JScrollPane();
        tblDoctorDay = new javax.swing.JTable();
        cardFinance = new javax.swing.JPanel();
        lblFinanceTitle = new javax.swing.JLabel();
        lblFinanceSub = new javax.swing.JLabel();
        scrFinance = new javax.swing.JScrollPane();
        tblFinance = new javax.swing.JTable();
        cardLowStock = new javax.swing.JPanel();
        lblLowStockTitle = new javax.swing.JLabel();
        lblLowStockSub = new javax.swing.JLabel();
        scrLowStock = new javax.swing.JScrollPane();
        tblLowStock = new javax.swing.JTable();

        setBackground(new java.awt.Color(242, 247, 246));

        lblReportDate.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblReportDate.setForeground(new java.awt.Color(107, 127, 124));
        lblReportDate.setText("Report date");

        btnPrev.setBackground(new java.awt.Color(230, 245, 242));
        btnPrev.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnPrev.setForeground(new java.awt.Color(11, 118, 108));
        btnPrev.setText("<");
        btnPrev.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrevActionPerformed(evt);
            }
        });

        txtReportDate.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtReportDate.setForeground(new java.awt.Color(30, 43, 42));
        txtReportDate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtReportDateActionPerformed(evt);
            }
        });

        btnNext.setBackground(new java.awt.Color(230, 245, 242));
        btnNext.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnNext.setForeground(new java.awt.Color(11, 118, 108));
        btnNext.setText(">");
        btnNext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNextActionPerformed(evt);
            }
        });

        btnRun.setBackground(new java.awt.Color(15, 148, 136));
        btnRun.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnRun.setForeground(new java.awt.Color(255, 255, 255));
        btnRun.setText("Show report");
        btnRun.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRunActionPerformed(evt);
            }
        });

        lblRole.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblRole.setForeground(new java.awt.Color(107, 127, 124));
        lblRole.setText(" ");

        cardStatus.setBackground(new java.awt.Color(255, 255, 255));

        lblStatusTitle.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblStatusTitle.setForeground(new java.awt.Color(30, 43, 42));
        lblStatusTitle.setText("Appointments by status");

        lblStatusSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblStatusSub.setForeground(new java.awt.Color(107, 127, 124));
        lblStatusSub.setText(" ");


        tblStatus.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Status", "On this day", "All time"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrStatus.setViewportView(tblStatus);

        javax.swing.GroupLayout cardStatusLayout = new javax.swing.GroupLayout(cardStatus);
        cardStatus.setLayout(cardStatusLayout);
        cardStatusLayout.setHorizontalGroup(
            cardStatusLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardStatusLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblStatusTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardStatusLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblStatusSub, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardStatusLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(scrStatus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(18, 18, 18))
        );
        cardStatusLayout.setVerticalGroup(
            cardStatusLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardStatusLayout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addGroup(cardStatusLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblStatusTitle, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardStatusLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblStatusSub, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(cardStatusLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrStatus, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE))
                    .addGap(12, 12, 12))
        );

        cardDoctorDay.setBackground(new java.awt.Color(255, 255, 255));

        lblDoctorDayTitle.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblDoctorDayTitle.setForeground(new java.awt.Color(30, 43, 42));
        lblDoctorDayTitle.setText("Doctor schedules on this day");

        lblDoctorDaySub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblDoctorDaySub.setForeground(new java.awt.Color(107, 127, 124));
        lblDoctorDaySub.setText(" ");


        tblDoctorDay.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Doctor", "Department", "Booked", "Completed", "Hours"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrDoctorDay.setViewportView(tblDoctorDay);

        javax.swing.GroupLayout cardDoctorDayLayout = new javax.swing.GroupLayout(cardDoctorDay);
        cardDoctorDay.setLayout(cardDoctorDayLayout);
        cardDoctorDayLayout.setHorizontalGroup(
            cardDoctorDayLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardDoctorDayLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblDoctorDayTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardDoctorDayLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblDoctorDaySub, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardDoctorDayLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(scrDoctorDay, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(18, 18, 18))
        );
        cardDoctorDayLayout.setVerticalGroup(
            cardDoctorDayLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardDoctorDayLayout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addGroup(cardDoctorDayLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblDoctorDayTitle, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardDoctorDayLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblDoctorDaySub, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(cardDoctorDayLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrDoctorDay, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE))
                    .addGap(12, 12, 12))
        );

        cardFinance.setBackground(new java.awt.Color(255, 255, 255));

        lblFinanceTitle.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblFinanceTitle.setForeground(new java.awt.Color(30, 43, 42));
        lblFinanceTitle.setText("Billing summary");

        lblFinanceSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblFinanceSub.setForeground(new java.awt.Color(107, 127, 124));
        lblFinanceSub.setText(" ");


        tblFinance.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Item", "Value"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrFinance.setViewportView(tblFinance);

        javax.swing.GroupLayout cardFinanceLayout = new javax.swing.GroupLayout(cardFinance);
        cardFinance.setLayout(cardFinanceLayout);
        cardFinanceLayout.setHorizontalGroup(
            cardFinanceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFinanceLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblFinanceTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFinanceLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblFinanceSub, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFinanceLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(scrFinance, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(18, 18, 18))
        );
        cardFinanceLayout.setVerticalGroup(
            cardFinanceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardFinanceLayout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addGroup(cardFinanceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblFinanceTitle, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardFinanceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblFinanceSub, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(cardFinanceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrFinance, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE))
                    .addGap(12, 12, 12))
        );

        cardLowStock.setBackground(new java.awt.Color(255, 255, 255));

        lblLowStockTitle.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblLowStockTitle.setForeground(new java.awt.Color(30, 43, 42));
        lblLowStockTitle.setText("Low-stock medication");

        lblLowStockSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblLowStockSub.setForeground(new java.awt.Color(107, 127, 124));
        lblLowStockSub.setText(" ");


        tblLowStock.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Medication", "In stock", "Reorder level"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrLowStock.setViewportView(tblLowStock);

        javax.swing.GroupLayout cardLowStockLayout = new javax.swing.GroupLayout(cardLowStock);
        cardLowStock.setLayout(cardLowStockLayout);
        cardLowStockLayout.setHorizontalGroup(
            cardLowStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardLowStockLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblLowStockTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardLowStockLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblLowStockSub, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardLowStockLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(scrLowStock, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(18, 18, 18))
        );
        cardLowStockLayout.setVerticalGroup(
            cardLowStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardLowStockLayout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addGroup(cardLowStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblLowStockTitle, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardLowStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblLowStockSub, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(cardLowStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrLowStock, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE))
                    .addGap(12, 12, 12))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(lblReportDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnPrev, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(txtReportDate, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(btnNext, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, 14)
                    .addComponent(btnRun, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(lblRole, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(28, 28, 28))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(cardStatus, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16)
                    .addComponent(cardDoctorDay, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(28, 28, 28))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(cardFinance, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16)
                    .addComponent(cardLowStock, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(28, 28, 28))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblReportDate, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnPrev, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtReportDate, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnNext, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnRun, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblRole, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(16, 16, 16)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(cardStatus, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cardDoctorDay, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(16, 16, 16)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(cardFinance, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                        .addComponent(cardLowStock, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE))
                    .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnRunActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRunActionPerformed
        if (Ui.run(this, () -> day = Formats.parseDate(txtReportDate.getText(), "Report date"))) {
            refresh();
        }
    }//GEN-LAST:event_btnRunActionPerformed

    private void txtReportDateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtReportDateActionPerformed
        btnRunActionPerformed(evt);
    }//GEN-LAST:event_txtReportDateActionPerformed

    private void btnPrevActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrevActionPerformed
        day = day.minusDays(1);
        refresh();
    }//GEN-LAST:event_btnPrevActionPerformed

    private void btnNextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNextActionPerformed
        day = day.plusDays(1);
        refresh();
    }//GEN-LAST:event_btnNextActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnNext;
    private javax.swing.JButton btnPrev;
    private javax.swing.JButton btnRun;
    private javax.swing.JPanel cardDoctorDay;
    private javax.swing.JPanel cardFinance;
    private javax.swing.JPanel cardLowStock;
    private javax.swing.JPanel cardStatus;
    private javax.swing.JLabel lblDoctorDaySub;
    private javax.swing.JLabel lblDoctorDayTitle;
    private javax.swing.JLabel lblFinanceSub;
    private javax.swing.JLabel lblFinanceTitle;
    private javax.swing.JLabel lblLowStockSub;
    private javax.swing.JLabel lblLowStockTitle;
    private javax.swing.JLabel lblReportDate;
    private javax.swing.JLabel lblRole;
    private javax.swing.JLabel lblStatusSub;
    private javax.swing.JLabel lblStatusTitle;
    private javax.swing.JScrollPane scrDoctorDay;
    private javax.swing.JScrollPane scrFinance;
    private javax.swing.JScrollPane scrLowStock;
    private javax.swing.JScrollPane scrStatus;
    private javax.swing.JTable tblDoctorDay;
    private javax.swing.JTable tblFinance;
    private javax.swing.JTable tblLowStock;
    private javax.swing.JTable tblStatus;
    private javax.swing.JTextField txtReportDate;
    // End of variables declaration//GEN-END:variables
}
