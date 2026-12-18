/*
 * Smart Hospital Management System - Programming II, Fall 2026
 * GUI form: open in NetBeans and use the Design tab to drag and drop components.
 */
package gui;

import gui.support.BarChart;
import gui.support.Directory;
import gui.support.Formats;
import gui.support.Refreshable;
import gui.support.Services;
import gui.support.Session;
import gui.support.Tables;
import gui.support.Theme;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import model.Appointment;
import model.AppointmentStatus;
import model.Doctor;
import model.Medication;
import service.ReportAccess;

/** Dashboard cards, weekly chart and today's schedule, all from the saved data. */
public class DashboardPanel extends javax.swing.JPanel implements Refreshable {

    private final Session session;
    private final BarChart chart = new BarChart();

    public DashboardPanel(Session session) {
        this.session = session;
        initComponents();
        pnlChart.add(chart, java.awt.BorderLayout.CENTER);
        Theme.apply(this);
        Tables.widths(tblSchedule, 70, 170, 170, 110);
    }

    @Override
    public void refresh() {
        ReportAccess reports = Services.reports(session);
        Directory dir = new Directory();
        show(lblPatientsValue, lblPatientsNote, () -> String.valueOf(reports.getPatientCount()), "in the system");
        show(lblTodayValue, lblTodayNote, () -> String.valueOf(reports.getAppointmentsOn(LocalDate.now()).size()), "booked for today");
        show(lblWaitingValue, lblWaitingNote, () -> String.valueOf(reports.getWaitingPatientCount()), "patients in the queue");
        show(lblRevenueValue, lblRevenueNote, () -> Formats.money(reports.getRevenueCollected()), "payments received");
        show(lblCompletedValue, lblCompletedNote,
                () -> String.valueOf(reports.getAppointmentCountByStatus(AppointmentStatus.COMPLETED)), "all time");
        show(lblCancelledValue, lblCancelledNote,
                () -> String.valueOf(reports.getAppointmentCountByStatus(AppointmentStatus.CANCELLED)), "all time");
        show(lblLowStockValue, lblLowStockNote, () -> {
            List<Medication> low = reports.getLowStockMedications();
            StringBuilder names = new StringBuilder();
            for (Medication m : low) {
                names.append(names.length() == 0 ? "" : ", ").append(m.getName());
            }
            lblLowStockNote.setText(low.isEmpty() ? "stock is fine" : names.toString());
            return String.valueOf(low.size());
        }, null);
        int active = 0;
        for (Doctor d : dir.doctors()) {
            if (d.isActive()) {
                active++;
            }
        }
        lblDoctorsValue.setText(String.valueOf(active));
        lblDoctorsNote.setText(dir.doctors().size() + " doctors in total");
        lblLowStockValue.setForeground("0".equals(lblLowStockValue.getText()) ? Theme.TEXT : Theme.DANGER);
        refreshChartAndSchedule(reports, dir);
    }

    private interface Value {
        String get();
    }

    /** Fills one card; a role that may not see the number gets a dash instead. */
    private void show(javax.swing.JLabel value, javax.swing.JLabel note, Value v, String noteText) {
        try {
            value.setText(v.get());
            if (noteText != null) {
                note.setText(noteText);
            }
        } catch (SecurityException e) {
            value.setText("-");
            note.setText("not available for your role");
        }
    }

    private void refreshChartAndSchedule(ReportAccess reports, Directory dir) {
        List<Object[]> rows = new ArrayList<>();
        try {
            List<String> labels = new ArrayList<>();
            List<Integer> values = new ArrayList<>();
            for (int i = 6; i >= 0; i--) {
                LocalDate day = LocalDate.now().minusDays(i);
                int count = 0;
                for (Appointment a : reports.getAppointmentsOn(day)) {
                    if (a.getStatus() != AppointmentStatus.CANCELLED) {
                        count++;
                    }
                }
                labels.add(i == 0 ? "Today" : day.format(java.time.format.DateTimeFormatter.ofPattern("EEE")));
                values.add(count);
            }
            chart.setData(labels, values);
            List<Appointment> today = reports.getAppointmentsOn(LocalDate.now());
            today.sort((a, b) -> a.getDateTime().compareTo(b.getDateTime()));
            for (Appointment a : today) {
                rows.add(new Object[]{Formats.time(a.getDateTime().toLocalTime()), dir.patientName(a.getPatientId()),
                    dir.doctorName(a.getDoctorId()), a.getStatus().name()});
            }
            lblScheduleSub.setText(today.isEmpty() ? "No appointments booked for today" : today.size() + " appointments today");
        } catch (SecurityException e) {
            lblChartSub.setText("Appointment data is not available for your role");
            lblScheduleSub.setText("Appointment data is not available for your role");
        }
        Tables.fill(tblSchedule, rows);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cardPatients = new javax.swing.JPanel();
        lblPatientsCaption = new javax.swing.JLabel();
        lblPatientsValue = new javax.swing.JLabel();
        lblPatientsNote = new javax.swing.JLabel();
        cardToday = new javax.swing.JPanel();
        lblTodayCaption = new javax.swing.JLabel();
        lblTodayValue = new javax.swing.JLabel();
        lblTodayNote = new javax.swing.JLabel();
        cardWaiting = new javax.swing.JPanel();
        lblWaitingCaption = new javax.swing.JLabel();
        lblWaitingValue = new javax.swing.JLabel();
        lblWaitingNote = new javax.swing.JLabel();
        cardRevenue = new javax.swing.JPanel();
        lblRevenueCaption = new javax.swing.JLabel();
        lblRevenueValue = new javax.swing.JLabel();
        lblRevenueNote = new javax.swing.JLabel();
        cardCompleted = new javax.swing.JPanel();
        lblCompletedCaption = new javax.swing.JLabel();
        lblCompletedValue = new javax.swing.JLabel();
        lblCompletedNote = new javax.swing.JLabel();
        cardCancelled = new javax.swing.JPanel();
        lblCancelledCaption = new javax.swing.JLabel();
        lblCancelledValue = new javax.swing.JLabel();
        lblCancelledNote = new javax.swing.JLabel();
        cardLowStock = new javax.swing.JPanel();
        lblLowStockCaption = new javax.swing.JLabel();
        lblLowStockValue = new javax.swing.JLabel();
        lblLowStockNote = new javax.swing.JLabel();
        cardDoctors = new javax.swing.JPanel();
        lblDoctorsCaption = new javax.swing.JLabel();
        lblDoctorsValue = new javax.swing.JLabel();
        lblDoctorsNote = new javax.swing.JLabel();
        cardChart = new javax.swing.JPanel();
        lblChartTitle = new javax.swing.JLabel();
        lblChartSub = new javax.swing.JLabel();
        pnlChart = new javax.swing.JPanel();
        cardSchedule = new javax.swing.JPanel();
        lblScheduleTitle = new javax.swing.JLabel();
        lblScheduleSub = new javax.swing.JLabel();
        scrSchedule = new javax.swing.JScrollPane();
        tblSchedule = new javax.swing.JTable();

        setBackground(new java.awt.Color(242, 247, 246));

        cardPatients.setBackground(new java.awt.Color(255, 255, 255));

        lblPatientsCaption.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblPatientsCaption.setForeground(new java.awt.Color(107, 127, 124));
        lblPatientsCaption.setText("REGISTERED PATIENTS");

        lblPatientsValue.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblPatientsValue.setForeground(new java.awt.Color(30, 43, 42));
        lblPatientsValue.setText("0");

        lblPatientsNote.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblPatientsNote.setForeground(new java.awt.Color(107, 127, 124));
        lblPatientsNote.setText(" ");

        javax.swing.GroupLayout cardPatientsLayout = new javax.swing.GroupLayout(cardPatients);
        cardPatients.setLayout(cardPatientsLayout);
        cardPatientsLayout.setHorizontalGroup(
            cardPatientsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardPatientsLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblPatientsCaption, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardPatientsLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblPatientsValue, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardPatientsLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblPatientsNote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
        );
        cardPatientsLayout.setVerticalGroup(
            cardPatientsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardPatientsLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(cardPatientsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblPatientsCaption, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(4, 4, 4)
                    .addGroup(cardPatientsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblPatientsValue, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardPatientsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblPatientsNote, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(14, 14, Short.MAX_VALUE))
        );

        cardToday.setBackground(new java.awt.Color(255, 255, 255));

        lblTodayCaption.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTodayCaption.setForeground(new java.awt.Color(107, 127, 124));
        lblTodayCaption.setText("TODAY'S APPOINTMENTS");

        lblTodayValue.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblTodayValue.setForeground(new java.awt.Color(30, 43, 42));
        lblTodayValue.setText("0");

        lblTodayNote.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblTodayNote.setForeground(new java.awt.Color(107, 127, 124));
        lblTodayNote.setText(" ");

        javax.swing.GroupLayout cardTodayLayout = new javax.swing.GroupLayout(cardToday);
        cardToday.setLayout(cardTodayLayout);
        cardTodayLayout.setHorizontalGroup(
            cardTodayLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardTodayLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblTodayCaption, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardTodayLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblTodayValue, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardTodayLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblTodayNote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
        );
        cardTodayLayout.setVerticalGroup(
            cardTodayLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardTodayLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(cardTodayLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblTodayCaption, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(4, 4, 4)
                    .addGroup(cardTodayLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblTodayValue, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardTodayLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblTodayNote, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(14, 14, Short.MAX_VALUE))
        );

        cardWaiting.setBackground(new java.awt.Color(255, 255, 255));

        lblWaitingCaption.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblWaitingCaption.setForeground(new java.awt.Color(107, 127, 124));
        lblWaitingCaption.setText("WAITING NOW");

        lblWaitingValue.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblWaitingValue.setForeground(new java.awt.Color(30, 43, 42));
        lblWaitingValue.setText("0");

        lblWaitingNote.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblWaitingNote.setForeground(new java.awt.Color(107, 127, 124));
        lblWaitingNote.setText(" ");

        javax.swing.GroupLayout cardWaitingLayout = new javax.swing.GroupLayout(cardWaiting);
        cardWaiting.setLayout(cardWaitingLayout);
        cardWaitingLayout.setHorizontalGroup(
            cardWaitingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardWaitingLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblWaitingCaption, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardWaitingLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblWaitingValue, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardWaitingLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblWaitingNote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
        );
        cardWaitingLayout.setVerticalGroup(
            cardWaitingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardWaitingLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(cardWaitingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblWaitingCaption, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(4, 4, 4)
                    .addGroup(cardWaitingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblWaitingValue, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardWaitingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblWaitingNote, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(14, 14, Short.MAX_VALUE))
        );

        cardRevenue.setBackground(new java.awt.Color(255, 255, 255));

        lblRevenueCaption.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblRevenueCaption.setForeground(new java.awt.Color(107, 127, 124));
        lblRevenueCaption.setText("REVENUE COLLECTED");

        lblRevenueValue.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblRevenueValue.setForeground(new java.awt.Color(30, 43, 42));
        lblRevenueValue.setText("0");

        lblRevenueNote.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblRevenueNote.setForeground(new java.awt.Color(107, 127, 124));
        lblRevenueNote.setText(" ");

        javax.swing.GroupLayout cardRevenueLayout = new javax.swing.GroupLayout(cardRevenue);
        cardRevenue.setLayout(cardRevenueLayout);
        cardRevenueLayout.setHorizontalGroup(
            cardRevenueLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardRevenueLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblRevenueCaption, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardRevenueLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblRevenueValue, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardRevenueLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblRevenueNote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
        );
        cardRevenueLayout.setVerticalGroup(
            cardRevenueLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardRevenueLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(cardRevenueLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblRevenueCaption, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(4, 4, 4)
                    .addGroup(cardRevenueLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblRevenueValue, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardRevenueLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblRevenueNote, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(14, 14, Short.MAX_VALUE))
        );

        cardCompleted.setBackground(new java.awt.Color(255, 255, 255));

        lblCompletedCaption.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCompletedCaption.setForeground(new java.awt.Color(107, 127, 124));
        lblCompletedCaption.setText("COMPLETED CONSULTATIONS");

        lblCompletedValue.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblCompletedValue.setForeground(new java.awt.Color(30, 43, 42));
        lblCompletedValue.setText("0");

        lblCompletedNote.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblCompletedNote.setForeground(new java.awt.Color(107, 127, 124));
        lblCompletedNote.setText(" ");

        javax.swing.GroupLayout cardCompletedLayout = new javax.swing.GroupLayout(cardCompleted);
        cardCompleted.setLayout(cardCompletedLayout);
        cardCompletedLayout.setHorizontalGroup(
            cardCompletedLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardCompletedLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblCompletedCaption, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardCompletedLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblCompletedValue, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardCompletedLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblCompletedNote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
        );
        cardCompletedLayout.setVerticalGroup(
            cardCompletedLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardCompletedLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(cardCompletedLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblCompletedCaption, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(4, 4, 4)
                    .addGroup(cardCompletedLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblCompletedValue, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardCompletedLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblCompletedNote, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(14, 14, Short.MAX_VALUE))
        );

        cardCancelled.setBackground(new java.awt.Color(255, 255, 255));

        lblCancelledCaption.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCancelledCaption.setForeground(new java.awt.Color(107, 127, 124));
        lblCancelledCaption.setText("CANCELLATIONS");

        lblCancelledValue.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblCancelledValue.setForeground(new java.awt.Color(30, 43, 42));
        lblCancelledValue.setText("0");

        lblCancelledNote.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblCancelledNote.setForeground(new java.awt.Color(107, 127, 124));
        lblCancelledNote.setText(" ");

        javax.swing.GroupLayout cardCancelledLayout = new javax.swing.GroupLayout(cardCancelled);
        cardCancelled.setLayout(cardCancelledLayout);
        cardCancelledLayout.setHorizontalGroup(
            cardCancelledLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardCancelledLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblCancelledCaption, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardCancelledLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblCancelledValue, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardCancelledLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblCancelledNote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
        );
        cardCancelledLayout.setVerticalGroup(
            cardCancelledLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardCancelledLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(cardCancelledLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblCancelledCaption, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(4, 4, 4)
                    .addGroup(cardCancelledLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblCancelledValue, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardCancelledLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblCancelledNote, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(14, 14, Short.MAX_VALUE))
        );

        cardLowStock.setBackground(new java.awt.Color(255, 255, 255));

        lblLowStockCaption.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblLowStockCaption.setForeground(new java.awt.Color(107, 127, 124));
        lblLowStockCaption.setText("LOW-STOCK MEDICATION");

        lblLowStockValue.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblLowStockValue.setForeground(new java.awt.Color(30, 43, 42));
        lblLowStockValue.setText("0");

        lblLowStockNote.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblLowStockNote.setForeground(new java.awt.Color(107, 127, 124));
        lblLowStockNote.setText(" ");

        javax.swing.GroupLayout cardLowStockLayout = new javax.swing.GroupLayout(cardLowStock);
        cardLowStock.setLayout(cardLowStockLayout);
        cardLowStockLayout.setHorizontalGroup(
            cardLowStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardLowStockLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblLowStockCaption, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardLowStockLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblLowStockValue, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardLowStockLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblLowStockNote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
        );
        cardLowStockLayout.setVerticalGroup(
            cardLowStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardLowStockLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(cardLowStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblLowStockCaption, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(4, 4, 4)
                    .addGroup(cardLowStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblLowStockValue, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardLowStockLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblLowStockNote, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(14, 14, Short.MAX_VALUE))
        );

        cardDoctors.setBackground(new java.awt.Color(255, 255, 255));

        lblDoctorsCaption.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDoctorsCaption.setForeground(new java.awt.Color(107, 127, 124));
        lblDoctorsCaption.setText("ACTIVE DOCTORS");

        lblDoctorsValue.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblDoctorsValue.setForeground(new java.awt.Color(30, 43, 42));
        lblDoctorsValue.setText("0");

        lblDoctorsNote.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblDoctorsNote.setForeground(new java.awt.Color(107, 127, 124));
        lblDoctorsNote.setText(" ");

        javax.swing.GroupLayout cardDoctorsLayout = new javax.swing.GroupLayout(cardDoctors);
        cardDoctors.setLayout(cardDoctorsLayout);
        cardDoctorsLayout.setHorizontalGroup(
            cardDoctorsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardDoctorsLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblDoctorsCaption, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardDoctorsLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblDoctorsValue, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardDoctorsLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblDoctorsNote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
        );
        cardDoctorsLayout.setVerticalGroup(
            cardDoctorsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardDoctorsLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(cardDoctorsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblDoctorsCaption, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(4, 4, 4)
                    .addGroup(cardDoctorsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblDoctorsValue, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardDoctorsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblDoctorsNote, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(14, 14, Short.MAX_VALUE))
        );

        cardChart.setBackground(new java.awt.Color(255, 255, 255));

        lblChartTitle.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblChartTitle.setForeground(new java.awt.Color(30, 43, 42));
        lblChartTitle.setText("Appointments in the last 7 days");

        lblChartSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblChartSub.setForeground(new java.awt.Color(107, 127, 124));
        lblChartSub.setText("All doctors, every status except cancelled");

        pnlChart.setBackground(new java.awt.Color(255, 255, 255));
        pnlChart.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout cardChartLayout = new javax.swing.GroupLayout(cardChart);
        cardChart.setLayout(cardChartLayout);
        cardChartLayout.setHorizontalGroup(
            cardChartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardChartLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(lblChartTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardChartLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(lblChartSub, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardChartLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(pnlChart, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(20, 20, 20))
        );
        cardChartLayout.setVerticalGroup(
            cardChartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardChartLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addGroup(cardChartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblChartTitle, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardChartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblChartSub, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(cardChartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(pnlChart, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                    .addGap(18, 18, 18))
        );

        cardSchedule.setBackground(new java.awt.Color(255, 255, 255));

        lblScheduleTitle.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblScheduleTitle.setForeground(new java.awt.Color(30, 43, 42));
        lblScheduleTitle.setText("Today's schedule");

        lblScheduleSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblScheduleSub.setForeground(new java.awt.Color(107, 127, 124));
        lblScheduleSub.setText("Appointments booked for today");


        tblSchedule.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Time", "Patient", "Doctor", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrSchedule.setViewportView(tblSchedule);

        javax.swing.GroupLayout cardScheduleLayout = new javax.swing.GroupLayout(cardSchedule);
        cardSchedule.setLayout(cardScheduleLayout);
        cardScheduleLayout.setHorizontalGroup(
            cardScheduleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardScheduleLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(lblScheduleTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardScheduleLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(lblScheduleSub, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardScheduleLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(scrSchedule, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(20, 20, 20))
        );
        cardScheduleLayout.setVerticalGroup(
            cardScheduleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardScheduleLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addGroup(cardScheduleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblScheduleTitle, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardScheduleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblScheduleSub, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, 10)
                    .addGroup(cardScheduleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrSchedule, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                    .addGap(14, 14, 14))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(cardPatients, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16)
                    .addComponent(cardToday, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16)
                    .addComponent(cardWaiting, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16)
                    .addComponent(cardRevenue, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(28, 28, 28))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(cardCompleted, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16)
                    .addComponent(cardCancelled, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16)
                    .addComponent(cardLowStock, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16)
                    .addComponent(cardDoctors, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(28, 28, 28))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(cardChart, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16)
                    .addComponent(cardSchedule, javax.swing.GroupLayout.DEFAULT_SIZE, 460, Short.MAX_VALUE)
                    .addGap(28, 28, 28))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(cardPatients, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cardToday, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cardWaiting, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cardRevenue, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(16, 16, 16)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(cardCompleted, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cardCancelled, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cardLowStock, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cardDoctors, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(16, 16, 16)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(cardChart, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE)
                        .addComponent(cardSchedule, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE))
                    .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel cardCancelled;
    private javax.swing.JPanel cardChart;
    private javax.swing.JPanel cardCompleted;
    private javax.swing.JPanel cardDoctors;
    private javax.swing.JPanel cardLowStock;
    private javax.swing.JPanel cardPatients;
    private javax.swing.JPanel cardRevenue;
    private javax.swing.JPanel cardSchedule;
    private javax.swing.JPanel cardToday;
    private javax.swing.JPanel cardWaiting;
    private javax.swing.JLabel lblCancelledCaption;
    private javax.swing.JLabel lblCancelledNote;
    private javax.swing.JLabel lblCancelledValue;
    private javax.swing.JLabel lblChartSub;
    private javax.swing.JLabel lblChartTitle;
    private javax.swing.JLabel lblCompletedCaption;
    private javax.swing.JLabel lblCompletedNote;
    private javax.swing.JLabel lblCompletedValue;
    private javax.swing.JLabel lblDoctorsCaption;
    private javax.swing.JLabel lblDoctorsNote;
    private javax.swing.JLabel lblDoctorsValue;
    private javax.swing.JLabel lblLowStockCaption;
    private javax.swing.JLabel lblLowStockNote;
    private javax.swing.JLabel lblLowStockValue;
    private javax.swing.JLabel lblPatientsCaption;
    private javax.swing.JLabel lblPatientsNote;
    private javax.swing.JLabel lblPatientsValue;
    private javax.swing.JLabel lblRevenueCaption;
    private javax.swing.JLabel lblRevenueNote;
    private javax.swing.JLabel lblRevenueValue;
    private javax.swing.JLabel lblScheduleSub;
    private javax.swing.JLabel lblScheduleTitle;
    private javax.swing.JLabel lblTodayCaption;
    private javax.swing.JLabel lblTodayNote;
    private javax.swing.JLabel lblTodayValue;
    private javax.swing.JLabel lblWaitingCaption;
    private javax.swing.JLabel lblWaitingNote;
    private javax.swing.JLabel lblWaitingValue;
    private javax.swing.JPanel pnlChart;
    private javax.swing.JScrollPane scrSchedule;
    private javax.swing.JTable tblSchedule;
    // End of variables declaration//GEN-END:variables
}
