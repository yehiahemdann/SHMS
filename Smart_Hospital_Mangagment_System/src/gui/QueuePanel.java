/*
 * Smart Hospital Management System - Programming II, Fall 2026
 * GUI form: open in NetBeans and use the Design tab to drag and drop components.
 */
package gui;

import gui.support.Directory;
import gui.support.Formats;
import gui.support.Navigator;
import gui.support.Refreshable;
import gui.support.Services;
import gui.support.Session;
import gui.support.Tables;
import gui.support.Theme;
import gui.support.Ui;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import model.Appointment;
import model.QueueEntry;
import model.QueueStatus;
import model.UserRole;
import service.QueueObserver;
import service.QueueService;

/**
 * Live queue. It is a QueueObserver: every queue change made through this screen
 * updates it at once, and a timer reloads every few seconds so changes from other
 * open windows (another receptionist or doctor) also appear.
 */
public class QueuePanel extends javax.swing.JPanel implements Refreshable, QueueObserver {

    private final Session session;
    private final Navigator navigator;
    private final javax.swing.Timer timer;

    public QueuePanel(Session session, Navigator navigator) {
        this.session = session;
        this.navigator = navigator;
        initComponents();
        Theme.apply(this);
        Tables.widths(tblQueue, 60, 170, 160, 70, 130, 90, 80, 110);
        btnStart.setVisible(session.is(UserRole.DOCTOR));
        timer = new javax.swing.Timer(5000, e -> {
            if (isShowing()) {
                refresh();
            }
        });
        timer.start();
    }

    /** A queue service that reports its changes back to this screen. */
    private QueueService queue() {
        QueueService q = Services.queue();
        q.addObserver(this);
        return q;
    }

    @Override
    public void onQueueChanged(ArrayList<QueueEntry> queueEntries) {
        show(queueEntries);
    }

    @Override
    public void refresh() {
        show(Services.queue().getAllEntries());
    }

    private void show(List<QueueEntry> all) {
        String keep = Tables.selected(tblQueue, 7);
        Directory dir = new Directory();
        List<QueueEntry> today = new ArrayList<>();
        int waiting = 0, called = 0, inRoom = 0, done = 0;
        for (QueueEntry e : all) {
            if (e.getCheckInTime() == null || !e.getCheckInTime().toLocalDate().equals(LocalDate.now())) {
                continue;
            }
            today.add(e);
            switch (e.getStatus()) {
                case WAITING: waiting++; break;
                case CALLED: called++; break;
                case IN_CONSULTATION: inRoom++; break;
                case COMPLETED: done++; break;
                default: break;
            }
        }
        // waiting patients in the order they will be called, then everyone else by token
        List<QueueEntry> ordered = new ArrayList<>(Services.queue().getWaitingEntries());
        today.sort((a, b) -> Integer.compare(a.getTokenNumber(), b.getTokenNumber()));
        for (QueueEntry e : today) {
            if (e.getStatus() != QueueStatus.WAITING) {
                ordered.add(e);
            }
        }
        List<Object[]> rows = new ArrayList<>();
        String serving = null;
        for (QueueEntry e : ordered) {
            if (!e.getCheckInTime().toLocalDate().equals(LocalDate.now())) {
                continue;
            }
            Appointment a = dir.appointment(e.getAppointmentId());
            String patient = a == null ? "?" : dir.patientName(a.getPatientId());
            String doctor = a == null ? "?" : dir.doctorName(a.getDoctorId());
            long minutes = Duration.between(e.getCheckInTime(), LocalDateTime.now()).toMinutes();
            boolean open = e.getStatus() == QueueStatus.WAITING || e.getStatus() == QueueStatus.CALLED;
            rows.add(new Object[]{"#" + e.getTokenNumber(), patient, doctor, e.isPriority() ? "PRIORITY" : "",
                e.getStatus().name(), Formats.time(e.getCheckInTime().toLocalTime()), open ? minutes + " min" : "", e.getId()});
            if (e.getStatus() == QueueStatus.CALLED || e.getStatus() == QueueStatus.IN_CONSULTATION) {
                serving = "#" + e.getTokenNumber() + "  " + patient + "  ->  " + doctor;
            }
        }
        Tables.fill(tblQueue, rows);
        if (keep != null) {
            for (int i = 0; i < tblQueue.getRowCount(); i++) {
                if (keep.equals(tblQueue.getValueAt(i, 7))) {
                    tblQueue.setRowSelectionInterval(i, i);
                }
            }
        }
        lblWaitingValue.setText(String.valueOf(waiting));
        lblCalledValue.setText(String.valueOf(called));
        lblInRoomValue.setText(String.valueOf(inRoom));
        lblDoneValue.setText(String.valueOf(done));
        lblWaitingNote.setText(waiting == 0 ? "queue is empty" : "next: " + rows.get(0)[1]);
        lblNowServing.setText(serving == null ? "Now serving: nobody yet" : "Now serving: " + serving);
        lblUpdated.setText(rows.isEmpty() ? "Nobody has checked in today. Check patients in from Appointments."
                : "Updated " + Formats.time(java.time.LocalTime.now()));
    }

    private String selectedEntry(String action) {
        String id = Tables.selected(tblQueue, 7);
        if (id == null) {
            Ui.warn(this, "Select a patient in the queue to " + action + ".");
        }
        return id;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cardWaiting = new javax.swing.JPanel();
        lblWaitingCaption = new javax.swing.JLabel();
        lblWaitingValue = new javax.swing.JLabel();
        lblWaitingNote = new javax.swing.JLabel();
        cardCalled = new javax.swing.JPanel();
        lblCalledCaption = new javax.swing.JLabel();
        lblCalledValue = new javax.swing.JLabel();
        lblCalledNote = new javax.swing.JLabel();
        cardInRoom = new javax.swing.JPanel();
        lblInRoomCaption = new javax.swing.JLabel();
        lblInRoomValue = new javax.swing.JLabel();
        lblInRoomNote = new javax.swing.JLabel();
        cardDone = new javax.swing.JPanel();
        lblDoneCaption = new javax.swing.JLabel();
        lblDoneValue = new javax.swing.JLabel();
        lblDoneNote = new javax.swing.JLabel();
        lblQueueTitle = new javax.swing.JLabel();
        lblOrder = new javax.swing.JLabel();
        btnRefresh = new javax.swing.JButton();
        btnNoResponse = new javax.swing.JButton();
        btnStart = new javax.swing.JButton();
        btnCallNext = new javax.swing.JButton();
        cardQueue = new javax.swing.JPanel();
        scrQueue = new javax.swing.JScrollPane();
        tblQueue = new javax.swing.JTable();
        lblNowServing = new javax.swing.JLabel();
        lblUpdated = new javax.swing.JLabel();

        setBackground(new java.awt.Color(242, 247, 246));

        cardWaiting.setBackground(new java.awt.Color(255, 255, 255));

        lblWaitingCaption.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblWaitingCaption.setForeground(new java.awt.Color(107, 127, 124));
        lblWaitingCaption.setText("WAITING");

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

        cardCalled.setBackground(new java.awt.Color(255, 255, 255));

        lblCalledCaption.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblCalledCaption.setForeground(new java.awt.Color(107, 127, 124));
        lblCalledCaption.setText("CALLED");

        lblCalledValue.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblCalledValue.setForeground(new java.awt.Color(30, 43, 42));
        lblCalledValue.setText("0");

        lblCalledNote.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblCalledNote.setForeground(new java.awt.Color(107, 127, 124));
        lblCalledNote.setText(" ");

        javax.swing.GroupLayout cardCalledLayout = new javax.swing.GroupLayout(cardCalled);
        cardCalled.setLayout(cardCalledLayout);
        cardCalledLayout.setHorizontalGroup(
            cardCalledLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardCalledLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblCalledCaption, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardCalledLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblCalledValue, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardCalledLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblCalledNote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
        );
        cardCalledLayout.setVerticalGroup(
            cardCalledLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardCalledLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(cardCalledLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblCalledCaption, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(4, 4, 4)
                    .addGroup(cardCalledLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblCalledValue, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardCalledLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblCalledNote, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(14, 14, Short.MAX_VALUE))
        );

        cardInRoom.setBackground(new java.awt.Color(255, 255, 255));

        lblInRoomCaption.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblInRoomCaption.setForeground(new java.awt.Color(107, 127, 124));
        lblInRoomCaption.setText("IN CONSULTATION");

        lblInRoomValue.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblInRoomValue.setForeground(new java.awt.Color(30, 43, 42));
        lblInRoomValue.setText("0");

        lblInRoomNote.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblInRoomNote.setForeground(new java.awt.Color(107, 127, 124));
        lblInRoomNote.setText(" ");

        javax.swing.GroupLayout cardInRoomLayout = new javax.swing.GroupLayout(cardInRoom);
        cardInRoom.setLayout(cardInRoomLayout);
        cardInRoomLayout.setHorizontalGroup(
            cardInRoomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardInRoomLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblInRoomCaption, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardInRoomLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblInRoomValue, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardInRoomLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblInRoomNote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
        );
        cardInRoomLayout.setVerticalGroup(
            cardInRoomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardInRoomLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(cardInRoomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblInRoomCaption, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(4, 4, 4)
                    .addGroup(cardInRoomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblInRoomValue, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardInRoomLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblInRoomNote, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(14, 14, Short.MAX_VALUE))
        );

        cardDone.setBackground(new java.awt.Color(255, 255, 255));

        lblDoneCaption.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblDoneCaption.setForeground(new java.awt.Color(107, 127, 124));
        lblDoneCaption.setText("COMPLETED TODAY");

        lblDoneValue.setFont(new java.awt.Font("Segoe UI", 1, 26)); // NOI18N
        lblDoneValue.setForeground(new java.awt.Color(30, 43, 42));
        lblDoneValue.setText("0");

        lblDoneNote.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblDoneNote.setForeground(new java.awt.Color(107, 127, 124));
        lblDoneNote.setText(" ");

        javax.swing.GroupLayout cardDoneLayout = new javax.swing.GroupLayout(cardDone);
        cardDone.setLayout(cardDoneLayout);
        cardDoneLayout.setHorizontalGroup(
            cardDoneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardDoneLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblDoneCaption, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardDoneLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblDoneValue, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardDoneLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addComponent(lblDoneNote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, Short.MAX_VALUE))
        );
        cardDoneLayout.setVerticalGroup(
            cardDoneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardDoneLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(cardDoneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblDoneCaption, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(4, 4, 4)
                    .addGroup(cardDoneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblDoneValue, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardDoneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblDoneNote, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(14, 14, Short.MAX_VALUE))
        );

        lblQueueTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblQueueTitle.setForeground(new java.awt.Color(30, 43, 42));
        lblQueueTitle.setText("Today's queue");

        lblOrder.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblOrder.setForeground(new java.awt.Color(107, 127, 124));
        lblOrder.setText("Priority cases first, then by arrival time");

        btnRefresh.setBackground(new java.awt.Color(230, 245, 242));
        btnRefresh.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnRefresh.setForeground(new java.awt.Color(11, 118, 108));
        btnRefresh.setText("Refresh");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });

        btnNoResponse.setBackground(new java.awt.Color(230, 245, 242));
        btnNoResponse.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnNoResponse.setForeground(new java.awt.Color(11, 118, 108));
        btnNoResponse.setText("No response");
        btnNoResponse.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNoResponseActionPerformed(evt);
            }
        });

        btnStart.setBackground(new java.awt.Color(230, 245, 242));
        btnStart.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnStart.setForeground(new java.awt.Color(11, 118, 108));
        btnStart.setText("Start consultation");
        btnStart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnStartActionPerformed(evt);
            }
        });

        btnCallNext.setBackground(new java.awt.Color(15, 148, 136));
        btnCallNext.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCallNext.setForeground(new java.awt.Color(255, 255, 255));
        btnCallNext.setText("Call next patient");
        btnCallNext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCallNextActionPerformed(evt);
            }
        });

        cardQueue.setBackground(new java.awt.Color(255, 255, 255));


        tblQueue.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Token", "Patient", "Doctor", "Priority", "Status", "Checked in", "Waiting", "Entry ID"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrQueue.setViewportView(tblQueue);

        javax.swing.GroupLayout cardQueueLayout = new javax.swing.GroupLayout(cardQueue);
        cardQueue.setLayout(cardQueueLayout);
        cardQueueLayout.setHorizontalGroup(
            cardQueueLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardQueueLayout.createSequentialGroup()
                    .addGap(4, 4, 4)
                    .addComponent(scrQueue, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(4, 4, 4))
        );
        cardQueueLayout.setVerticalGroup(
            cardQueueLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardQueueLayout.createSequentialGroup()
                    .addGap(4, 4, 4)
                    .addGroup(cardQueueLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrQueue, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 360, Short.MAX_VALUE))
                    .addGap(6, 6, 6))
        );

        lblNowServing.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblNowServing.setForeground(new java.awt.Color(11, 118, 108));
        lblNowServing.setText("Now serving: nobody yet");

        lblUpdated.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblUpdated.setForeground(new java.awt.Color(107, 127, 124));
        lblUpdated.setText(" ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(cardWaiting, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16)
                    .addComponent(cardCalled, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16)
                    .addComponent(cardInRoom, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16)
                    .addComponent(cardDone, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(28, 28, 28))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(lblQueueTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(10, 10, 10)
                    .addComponent(lblOrder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(btnRefresh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnNoResponse, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnStart, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnCallNext, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(28, 28, 28))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(cardQueue, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(28, 28, 28))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(lblNowServing, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(lblUpdated, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(28, 28, 28))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(cardWaiting, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cardCalled, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cardInRoom, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cardDone, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(18, 18, 18)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblQueueTitle, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblOrder, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnRefresh, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnNoResponse, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnStart, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnCallNext, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(cardQueue, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 360, Short.MAX_VALUE))
                    .addGap(12, 12, 12)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblNowServing, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblUpdated, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        refresh();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnCallNextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCallNextActionPerformed
        QueueEntry next = queue().callNext();
        if (next == null) {
            Ui.warn(this, "Nobody is waiting.");
            return;
        }
        Directory dir = new Directory();
        Appointment a = dir.appointment(next.getAppointmentId());
        Ui.success(this, "Calling token #" + next.getTokenNumber()
                + (a == null ? "" : " - " + dir.patientName(a.getPatientId()) + " to " + dir.doctorName(a.getDoctorId())));
    }//GEN-LAST:event_btnCallNextActionPerformed

    private void btnStartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStartActionPerformed
        String id = selectedEntry("start the consultation");
        if (id == null || !Ui.run(this, () -> session.require("start consultations", UserRole.DOCTOR))) {
            return;
        }
        if (queue().startConsultation(id)) {
            Ui.success(this, "Consultation started.");
            navigator.open("Consultation");
        } else {
            Ui.warn(this, "Only a patient who has been called can start a consultation. Click \"Call next patient\" first.");
        }
    }//GEN-LAST:event_btnStartActionPerformed

    private void btnNoResponseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNoResponseActionPerformed
        String id = selectedEntry("mark as not responding");
        if (id == null) {
            return;
        }
        if (!Ui.confirm(this, "The patient did not respond when called. Remove them from the queue and mark the appointment as no-show?")) {
            return;
        }
        if (queue().markSkipped(id)) {
            Ui.success(this, "Patient skipped and marked as no-show.");
        } else {
            Ui.warn(this, "Only a patient who has been called (status CALLED) can be skipped.");
        }
    }//GEN-LAST:event_btnNoResponseActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCallNext;
    private javax.swing.JButton btnNoResponse;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnStart;
    private javax.swing.JPanel cardCalled;
    private javax.swing.JPanel cardDone;
    private javax.swing.JPanel cardInRoom;
    private javax.swing.JPanel cardQueue;
    private javax.swing.JPanel cardWaiting;
    private javax.swing.JLabel lblCalledCaption;
    private javax.swing.JLabel lblCalledNote;
    private javax.swing.JLabel lblCalledValue;
    private javax.swing.JLabel lblDoneCaption;
    private javax.swing.JLabel lblDoneNote;
    private javax.swing.JLabel lblDoneValue;
    private javax.swing.JLabel lblInRoomCaption;
    private javax.swing.JLabel lblInRoomNote;
    private javax.swing.JLabel lblInRoomValue;
    private javax.swing.JLabel lblNowServing;
    private javax.swing.JLabel lblOrder;
    private javax.swing.JLabel lblQueueTitle;
    private javax.swing.JLabel lblUpdated;
    private javax.swing.JLabel lblWaitingCaption;
    private javax.swing.JLabel lblWaitingNote;
    private javax.swing.JLabel lblWaitingValue;
    private javax.swing.JScrollPane scrQueue;
    private javax.swing.JTable tblQueue;
    // End of variables declaration//GEN-END:variables
}
