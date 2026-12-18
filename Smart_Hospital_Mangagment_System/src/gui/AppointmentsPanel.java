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
import model.QueueEntry;
import model.UserRole;

/** Daily or weekly schedule with booking, rescheduling, cancelling and check-in. */
public class AppointmentsPanel extends javax.swing.JPanel implements Refreshable {

    private final Session session;
    private final List<String> doctorIds = new ArrayList<>();
    private LocalDate day = LocalDate.now();
    private boolean loading;

    public AppointmentsPanel(Session session) {
        this.session = session;
        initComponents();
        Theme.apply(this);
        Tables.widths(tblAppointments, 110, 95, 60, 170, 160, 130, 110);
        boolean canManage = session.is(UserRole.ADMINISTRATOR, UserRole.RECEPTIONIST);
        for (javax.swing.JComponent c : new javax.swing.JComponent[]{btnBook, btnCheckIn, btnReschedule, btnNoShow,
            btnCancelAppointment, chkPriority}) {
            c.setVisible(canManage);
        }
        txtDate.setText(Formats.date(day));
    }

    @Override
    public void refresh() {
        loading = true;
        Object chosen = cmbDoctor.getSelectedItem();
        cmbDoctor.removeAllItems();
        cmbDoctor.addItem("All doctors");
        doctorIds.clear();
        doctorIds.add(null);
        for (Doctor d : Services.doctors().getAllDoctors()) {
            cmbDoctor.addItem("Dr. " + d.getName() + (d.isActive() ? "" : " (inactive)"));
            doctorIds.add(d.getId());
        }
        if (chosen != null) {
            cmbDoctor.setSelectedItem(chosen);
        }
        loading = false;
        loadTable();
    }

    private void loadTable() {
        txtDate.setText(Formats.date(day));
        Directory dir = new Directory();
        String doctorId = cmbDoctor.getSelectedIndex() < 0 ? null : doctorIds.get(cmbDoctor.getSelectedIndex());
        LocalDate from = chkWeek.isSelected() ? day.minusDays(day.getDayOfWeek().getValue() % 7) : day;
        LocalDate to = chkWeek.isSelected() ? from.plusDays(6) : day;
        List<Appointment> list = new ArrayList<>();
        for (Appointment a : dir.appointments()) {
            LocalDate d = a.getDateTime().toLocalDate();
            if (!d.isBefore(from) && !d.isAfter(to) && (doctorId == null || doctorId.equals(a.getDoctorId()))) {
                list.add(a);
            }
        }
        list.sort((a, b) -> a.getDateTime().compareTo(b.getDateTime()));
        List<Object[]> rows = new ArrayList<>();
        for (Appointment a : list) {
            Doctor d = dir.doctor(a.getDoctorId());
            rows.add(new Object[]{a.getId(), Formats.DAY.format(a.getDateTime()), Formats.time(a.getDateTime().toLocalTime()),
                dir.patientName(a.getPatientId()), dir.doctorName(a.getDoctorId()), d == null ? "" : d.getDepartment(),
                a.getStatus().name()});
        }
        Tables.fill(tblAppointments, rows);
        String range = chkWeek.isSelected() ? "the week of " + Formats.DAY.format(from) : Formats.DAY.format(day);
        lblSelected.setText(rows.isEmpty() ? "No appointments on " + range + ". Click \"Book appointment\" to add one."
                : rows.size() + " appointments on " + range + ". Select one to manage it.");
    }

    private Appointment selected() {
        String id = Tables.selected(tblAppointments, 0);
        if (id == null) {
            Ui.warn(this, "Select an appointment in the table first.");
            return null;
        }
        return Services.appointments().findAppointmentById(id);
    }

    private java.awt.Frame owner() {
        return (java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this);
    }

    private void moveDay(int days) {
        day = day.plusDays(days);
        loadTable();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblDate = new javax.swing.JLabel();
        btnPrevDay = new javax.swing.JButton();
        txtDate = new javax.swing.JTextField();
        btnNextDay = new javax.swing.JButton();
        btnToday = new javax.swing.JButton();
        lblDoctorFilter = new javax.swing.JLabel();
        cmbDoctor = new javax.swing.JComboBox<String>();
        chkWeek = new javax.swing.JCheckBox();
        btnBook = new javax.swing.JButton();
        cardAppointments = new javax.swing.JPanel();
        scrAppointments = new javax.swing.JScrollPane();
        tblAppointments = new javax.swing.JTable();
        lblSelected = new javax.swing.JLabel();
        chkPriority = new javax.swing.JCheckBox();
        btnCheckIn = new javax.swing.JButton();
        btnReschedule = new javax.swing.JButton();
        btnNoShow = new javax.swing.JButton();
        btnCancelAppointment = new javax.swing.JButton();

        setBackground(new java.awt.Color(242, 247, 246));

        lblDate.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblDate.setForeground(new java.awt.Color(107, 127, 124));
        lblDate.setText("Date");

        btnPrevDay.setBackground(new java.awt.Color(230, 245, 242));
        btnPrevDay.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnPrevDay.setForeground(new java.awt.Color(11, 118, 108));
        btnPrevDay.setText("<");
        btnPrevDay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrevDayActionPerformed(evt);
            }
        });

        txtDate.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDate.setForeground(new java.awt.Color(30, 43, 42));
        txtDate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtDateActionPerformed(evt);
            }
        });

        btnNextDay.setBackground(new java.awt.Color(230, 245, 242));
        btnNextDay.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnNextDay.setForeground(new java.awt.Color(11, 118, 108));
        btnNextDay.setText(">");
        btnNextDay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNextDayActionPerformed(evt);
            }
        });

        btnToday.setBackground(new java.awt.Color(230, 245, 242));
        btnToday.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnToday.setForeground(new java.awt.Color(11, 118, 108));
        btnToday.setText("Today");
        btnToday.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTodayActionPerformed(evt);
            }
        });

        lblDoctorFilter.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblDoctorFilter.setForeground(new java.awt.Color(107, 127, 124));
        lblDoctorFilter.setText("Doctor");

        cmbDoctor.setBackground(new java.awt.Color(255, 255, 255));
        cmbDoctor.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbDoctor.setForeground(new java.awt.Color(30, 43, 42));
        cmbDoctor.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All doctors" }));
        cmbDoctor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbDoctorActionPerformed(evt);
            }
        });

        chkWeek.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        chkWeek.setForeground(new java.awt.Color(30, 43, 42));
        chkWeek.setText("Whole week");
        chkWeek.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkWeekActionPerformed(evt);
            }
        });

        btnBook.setBackground(new java.awt.Color(15, 148, 136));
        btnBook.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBook.setForeground(new java.awt.Color(255, 255, 255));
        btnBook.setText("+  Book appointment");
        btnBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBookActionPerformed(evt);
            }
        });

        cardAppointments.setBackground(new java.awt.Color(255, 255, 255));


        tblAppointments.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Date", "Time", "Patient", "Doctor", "Department", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblAppointments.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblAppointmentsMouseClicked(evt);
            }
        });
        scrAppointments.setViewportView(tblAppointments);

        javax.swing.GroupLayout cardAppointmentsLayout = new javax.swing.GroupLayout(cardAppointments);
        cardAppointments.setLayout(cardAppointmentsLayout);
        cardAppointmentsLayout.setHorizontalGroup(
            cardAppointmentsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardAppointmentsLayout.createSequentialGroup()
                    .addGap(4, 4, 4)
                    .addComponent(scrAppointments, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(4, 4, 4))
        );
        cardAppointmentsLayout.setVerticalGroup(
            cardAppointmentsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardAppointmentsLayout.createSequentialGroup()
                    .addGap(4, 4, 4)
                    .addGroup(cardAppointmentsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrAppointments, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE))
                    .addGap(6, 6, 6))
        );

        lblSelected.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblSelected.setForeground(new java.awt.Color(107, 127, 124));
        lblSelected.setText("Select an appointment to manage it");

        chkPriority.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        chkPriority.setForeground(new java.awt.Color(30, 43, 42));
        chkPriority.setText("Priority case");

        btnCheckIn.setBackground(new java.awt.Color(15, 148, 136));
        btnCheckIn.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCheckIn.setForeground(new java.awt.Color(255, 255, 255));
        btnCheckIn.setText("Check in");
        btnCheckIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCheckInActionPerformed(evt);
            }
        });

        btnReschedule.setBackground(new java.awt.Color(230, 245, 242));
        btnReschedule.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnReschedule.setForeground(new java.awt.Color(11, 118, 108));
        btnReschedule.setText("Reschedule");
        btnReschedule.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRescheduleActionPerformed(evt);
            }
        });

        btnNoShow.setBackground(new java.awt.Color(230, 245, 242));
        btnNoShow.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnNoShow.setForeground(new java.awt.Color(11, 118, 108));
        btnNoShow.setText("No-show");
        btnNoShow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNoShowActionPerformed(evt);
            }
        });

        btnCancelAppointment.setBackground(new java.awt.Color(251, 234, 234));
        btnCancelAppointment.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCancelAppointment.setForeground(new java.awt.Color(192, 58, 58));
        btnCancelAppointment.setText("Cancel appointment");
        btnCancelAppointment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelAppointmentActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(lblDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnPrevDay, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(txtDate, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(btnNextDay, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(btnToday, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(lblDoctorFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(cmbDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, 14)
                    .addComponent(chkWeek, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(btnBook, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(28, 28, 28))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(cardAppointments, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(28, 28, 28))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(lblSelected, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(chkPriority, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnCheckIn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnReschedule, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnNoShow, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnCancelAppointment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(28, 28, 28))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblDate, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnPrevDay, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtDate, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnNextDay, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnToday, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblDoctorFilter, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cmbDoctor, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(chkWeek, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnBook, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(14, 14, 14)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(cardAppointments, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE))
                    .addGap(12, 12, 12)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblSelected, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(chkPriority, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnCheckIn, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnReschedule, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnNoShow, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnCancelAppointment, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnPrevDayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrevDayActionPerformed
        moveDay(chkWeek.isSelected() ? -7 : -1);
    }//GEN-LAST:event_btnPrevDayActionPerformed

    private void btnNextDayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNextDayActionPerformed
        moveDay(chkWeek.isSelected() ? 7 : 1);
    }//GEN-LAST:event_btnNextDayActionPerformed

    private void btnTodayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTodayActionPerformed
        day = LocalDate.now();
        loadTable();
    }//GEN-LAST:event_btnTodayActionPerformed

    private void txtDateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDateActionPerformed
        if (Ui.run(this, () -> day = Formats.parseDate(txtDate.getText(), "Date"))) {
            loadTable();
        }
    }//GEN-LAST:event_txtDateActionPerformed

    private void cmbDoctorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbDoctorActionPerformed
        if (!loading) {
            loadTable();
        }
    }//GEN-LAST:event_cmbDoctorActionPerformed

    private void chkWeekActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkWeekActionPerformed
        loadTable();
    }//GEN-LAST:event_chkWeekActionPerformed

    private void tblAppointmentsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblAppointmentsMouseClicked
        String id = Tables.selected(tblAppointments, 0);
        if (id != null) {
            lblSelected.setText("Selected: " + Tables.selected(tblAppointments, 3) + " with "
                    + Tables.selected(tblAppointments, 4) + " at " + Tables.selected(tblAppointments, 2)
                    + "  (" + Tables.selected(tblAppointments, 6).replace('_', ' ') + ")");
        }
    }//GEN-LAST:event_tblAppointmentsMouseClicked

    private void btnBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBookActionPerformed
        AppointmentDialog dialog = new AppointmentDialog(owner(), null, day);
        dialog.setVisible(true);
        if (dialog.getResult() != null) {
            day = dialog.getResult().getDateTime().toLocalDate();
            loadTable();
            Ui.success(this, "Appointment booked for " + Formats.dateTime(dialog.getResult().getDateTime()) + ".");
        }
    }//GEN-LAST:event_btnBookActionPerformed

    private void btnRescheduleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRescheduleActionPerformed
        Appointment a = selected();
        if (a == null) {
            return;
        }
        if (a.getStatus() != AppointmentStatus.BOOKED) {
            Ui.warn(this, "Only booked appointments can be rescheduled. This one is " + a.getStatus().name().replace('_', ' ') + ".");
            return;
        }
        AppointmentDialog dialog = new AppointmentDialog(owner(), a, a.getDateTime().toLocalDate());
        dialog.setVisible(true);
        if (dialog.getResult() != null) {
            day = dialog.getResult().getDateTime().toLocalDate();
            loadTable();
            Ui.success(this, "Appointment moved to " + Formats.dateTime(dialog.getResult().getDateTime()) + ".");
        }
    }//GEN-LAST:event_btnRescheduleActionPerformed

    private void btnCancelAppointmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelAppointmentActionPerformed
        Appointment a = selected();
        if (a == null) {
            return;
        }
        if (a.getStatus() != AppointmentStatus.BOOKED) {
            Ui.warn(this, "Only booked appointments can be cancelled. This one is " + a.getStatus().name().replace('_', ' ') + ".");
            return;
        }
        if (Ui.confirm(this, "Cancel this appointment? This cannot be undone.")
                && Ui.run(this, () -> Services.appointments().cancelAppointment(a.getId()))) {
            loadTable();
            Ui.success(this, "Appointment cancelled.");
        }
    }//GEN-LAST:event_btnCancelAppointmentActionPerformed

    private void btnNoShowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNoShowActionPerformed
        Appointment a = selected();
        if (a == null) {
            return;
        }
        if (Ui.confirm(this, "Mark this patient as a no-show?")) {
            if (Services.appointments().changeAppointmentStatus(a.getId(), AppointmentStatus.NO_SHOW)) {
                loadTable();
                Ui.success(this, "Marked as no-show.");
            } else {
                Ui.warn(this, "A " + a.getStatus().name().replace('_', ' ') + " appointment cannot be marked as no-show.");
            }
        }
    }//GEN-LAST:event_btnNoShowActionPerformed

    private void btnCheckInActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCheckInActionPerformed
        Appointment a = selected();
        if (a == null) {
            return;
        }
        if (!a.getDateTime().toLocalDate().equals(LocalDate.now())
                && !Ui.confirm(this, "This appointment is not for today. Check the patient in anyway?")) {
            return;
        }
        QueueEntry[] entry = new QueueEntry[1];
        if (Ui.run(this, () -> entry[0] = Services.facade().checkInPatient(a.getId(), chkPriority.isSelected()))) {
            chkPriority.setSelected(false);
            loadTable();
            Ui.success(this, "Checked in. Queue token #" + entry[0].getTokenNumber()
                    + (entry[0].isPriority() ? " (priority)" : "") + ".");
        }
    }//GEN-LAST:event_btnCheckInActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBook;
    private javax.swing.JButton btnCancelAppointment;
    private javax.swing.JButton btnCheckIn;
    private javax.swing.JButton btnNextDay;
    private javax.swing.JButton btnNoShow;
    private javax.swing.JButton btnPrevDay;
    private javax.swing.JButton btnReschedule;
    private javax.swing.JButton btnToday;
    private javax.swing.JPanel cardAppointments;
    private javax.swing.JCheckBox chkPriority;
    private javax.swing.JCheckBox chkWeek;
    private javax.swing.JComboBox<String> cmbDoctor;
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblDoctorFilter;
    private javax.swing.JLabel lblSelected;
    private javax.swing.JScrollPane scrAppointments;
    private javax.swing.JTable tblAppointments;
    private javax.swing.JTextField txtDate;
    // End of variables declaration//GEN-END:variables
}
