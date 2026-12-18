/*
 * Smart Hospital Management System - Programming II, Fall 2026
 * GUI form: open in NetBeans and use the Design tab to drag and drop components.
 */
package gui;

import gui.support.Navigator;
import gui.support.Refreshable;
import gui.support.Session;
import gui.support.Theme;
import gui.support.Ui;
import gui.support.Words;
import java.awt.CardLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JPanel;
import model.User;
import model.UserRole;

/**
 * Main window: sidebar navigation on the left, the selected screen on the right.
 * Each user only sees the screens their role may use. Several main windows can be
 * open at once (one per signed-in user) and all of them work on the same files.
 */
public class MainFrame extends javax.swing.JFrame implements Ui.Notifier, Navigator {

    private final Session session;
    private final Map<String, JPanel> screens = new LinkedHashMap<>();
    private final Map<String, JButton> navButtons = new LinkedHashMap<>();
    private final Map<String, String[]> titles = new LinkedHashMap<>();
    private javax.swing.Timer noticeTimer;

    public MainFrame(User user) {
        this.session = new Session(user);
        initComponents();
        Theme.apply(getContentPane());
        lblUserName.setText(user.getUsername());
        lblUserRole.setText(Words.role(user.getRole()));
        lblToday.setText(java.time.LocalDate.now().format(
                java.time.format.DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy")));
        setTitle("Smart Hospital - " + user.getUsername() + " (" + Words.role(user.getRole()) + ")");
        buildScreens();
        setSize(1360, 840);
        setLocationRelativeTo(null);
        open("Dashboard");
    }

    /** Which screens each role may open. */
    private void buildScreens() {
        UserRole[] all = UserRole.values();
        register("Dashboard", btnNavDashboard, "Dashboard", "Today's numbers from the live data", all);
        register("Patients", btnNavPatients, "Patients", "Register, search and update patient records",
                UserRole.ADMINISTRATOR, UserRole.RECEPTIONIST);
        register("Doctors", btnNavDoctors, "Doctors and departments", "Working hours, fees and departments",
                UserRole.ADMINISTRATOR);
        register("Appointments", btnNavAppointments, "Appointments", "Book, reschedule, cancel and check patients in",
                UserRole.ADMINISTRATOR, UserRole.RECEPTIONIST, UserRole.DOCTOR);
        register("Queue", btnNavQueue, "Patient queue", "Live waiting list for today",
                UserRole.ADMINISTRATOR, UserRole.RECEPTIONIST, UserRole.DOCTOR);
        register("Consultation", btnNavConsultation, "Consultation", "Examine the patient, diagnose and prescribe",
                UserRole.DOCTOR);
        register("Pharmacy", btnNavPharmacy, "Pharmacy", "Inventory and dispensing of prescriptions",
                UserRole.ADMINISTRATOR, UserRole.PHARMACIST);
        register("Billing", btnNavBilling, "Billing", "Invoices, discounts and payments",
                UserRole.ADMINISTRATOR, UserRole.ACCOUNTANT);
        register("Reports", btnNavReports, "Reports", "Summaries for a chosen day",
                UserRole.ADMINISTRATOR, UserRole.ACCOUNTANT);
        register("Users", btnNavUsers, "User accounts", "Who can sign in and with which role",
                UserRole.ADMINISTRATOR);
    }

    private void register(String key, JButton button, String title, String subtitle, UserRole... roles) {
        if (!session.is(roles)) {
            button.setVisible(false);
            return;
        }
        navButtons.put(key, button);
        titles.put(key, new String[]{title, subtitle});
    }

    /** Creates a screen the first time it is opened. */
    private JPanel create(String key) {
        switch (key) {
            case "Dashboard": return new DashboardPanel(session);
            case "Patients": return new PatientsPanel(session);
            case "Doctors": return new DoctorsPanel(session);
            case "Appointments": return new AppointmentsPanel(session);
            case "Queue": return new QueuePanel(session, this);
            case "Consultation": return new ConsultationPanel(session);
            case "Pharmacy": return new PharmacyPanel(session);
            case "Billing": return new BillingPanel(session);
            case "Reports": return new ReportsPanel(session);
            case "Users": return new UsersPanel(session);
            default: throw new IllegalArgumentException("Unknown screen " + key);
        }
    }

    @Override
    public void open(String key) {
        if (!navButtons.containsKey(key)) {
            Ui.warn(this, "Your role cannot open the " + key + " screen.");
            return;
        }
        JPanel screen = screens.get(key);
        if (screen == null) {
            screen = create(key);
            screens.put(key, screen);
            pnlContent.add(screen, key);
        }
        for (Map.Entry<String, JButton> e : navButtons.entrySet()) {
            e.getValue().putClientProperty("nav.active", e.getKey().equals(key));
            e.getValue().repaint();
        }
        lblTitle.setText(titles.get(key)[0]);
        lblSubtitle.setText(titles.get(key)[1]);
        if (screen instanceof Refreshable) {
            ((Refreshable) screen).refresh();
        }
        ((CardLayout) pnlContent.getLayout()).show(pnlContent, key);
    }

    @Override
    public void showNotice(String message) {
        lblNotice.setText(message);
        if (noticeTimer != null) {
            noticeTimer.stop();
        }
        noticeTimer = new javax.swing.Timer(5000, e -> lblNotice.setText(" "));
        noticeTimer.setRepeats(false);
        noticeTimer.start();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlSidebar = new javax.swing.JPanel();
        lblHospital = new javax.swing.JLabel();
        lblHospitalSub = new javax.swing.JLabel();
        btnNavDashboard = new javax.swing.JButton();
        btnNavPatients = new javax.swing.JButton();
        btnNavDoctors = new javax.swing.JButton();
        btnNavAppointments = new javax.swing.JButton();
        btnNavQueue = new javax.swing.JButton();
        btnNavConsultation = new javax.swing.JButton();
        btnNavPharmacy = new javax.swing.JButton();
        btnNavBilling = new javax.swing.JButton();
        btnNavReports = new javax.swing.JButton();
        btnNavUsers = new javax.swing.JButton();
        lblUserName = new javax.swing.JLabel();
        lblUserRole = new javax.swing.JLabel();
        btnNewWindow = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        pnlMain = new javax.swing.JPanel();
        pnlHeader = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblNotice = new javax.swing.JLabel();
        lblToday = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        pnlContent = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Smart Hospital Management System");
        setMinimumSize(new java.awt.Dimension(1300, 780));

        pnlSidebar.setBackground(new java.awt.Color(14, 79, 74));
        pnlSidebar.setPreferredSize(new java.awt.Dimension(230, 760));

        lblHospital.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblHospital.setForeground(new java.awt.Color(255, 255, 255));
        lblHospital.setText("Smart Hospital");

        lblHospitalSub.setFont(new java.awt.Font("Segoe UI", 1, 10)); // NOI18N
        lblHospitalSub.setForeground(new java.awt.Color(159, 211, 203));
        lblHospitalSub.setText("MANAGEMENT SYSTEM");

        btnNavDashboard.setBackground(new java.awt.Color(14, 79, 74));
        btnNavDashboard.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavDashboard.setForeground(new java.awt.Color(200, 230, 225));
        btnNavDashboard.setText("Dashboard");
        btnNavDashboard.setHorizontalAlignment(2);
        btnNavDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavDashboardActionPerformed(evt);
            }
        });

        btnNavPatients.setBackground(new java.awt.Color(14, 79, 74));
        btnNavPatients.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavPatients.setForeground(new java.awt.Color(200, 230, 225));
        btnNavPatients.setText("Patients");
        btnNavPatients.setHorizontalAlignment(2);
        btnNavPatients.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavPatientsActionPerformed(evt);
            }
        });

        btnNavDoctors.setBackground(new java.awt.Color(14, 79, 74));
        btnNavDoctors.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavDoctors.setForeground(new java.awt.Color(200, 230, 225));
        btnNavDoctors.setText("Doctors");
        btnNavDoctors.setHorizontalAlignment(2);
        btnNavDoctors.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavDoctorsActionPerformed(evt);
            }
        });

        btnNavAppointments.setBackground(new java.awt.Color(14, 79, 74));
        btnNavAppointments.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavAppointments.setForeground(new java.awt.Color(200, 230, 225));
        btnNavAppointments.setText("Appointments");
        btnNavAppointments.setHorizontalAlignment(2);
        btnNavAppointments.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavAppointmentsActionPerformed(evt);
            }
        });

        btnNavQueue.setBackground(new java.awt.Color(14, 79, 74));
        btnNavQueue.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavQueue.setForeground(new java.awt.Color(200, 230, 225));
        btnNavQueue.setText("Patient queue");
        btnNavQueue.setHorizontalAlignment(2);
        btnNavQueue.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavQueueActionPerformed(evt);
            }
        });

        btnNavConsultation.setBackground(new java.awt.Color(14, 79, 74));
        btnNavConsultation.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavConsultation.setForeground(new java.awt.Color(200, 230, 225));
        btnNavConsultation.setText("Consultation");
        btnNavConsultation.setHorizontalAlignment(2);
        btnNavConsultation.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavConsultationActionPerformed(evt);
            }
        });

        btnNavPharmacy.setBackground(new java.awt.Color(14, 79, 74));
        btnNavPharmacy.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavPharmacy.setForeground(new java.awt.Color(200, 230, 225));
        btnNavPharmacy.setText("Pharmacy");
        btnNavPharmacy.setHorizontalAlignment(2);
        btnNavPharmacy.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavPharmacyActionPerformed(evt);
            }
        });

        btnNavBilling.setBackground(new java.awt.Color(14, 79, 74));
        btnNavBilling.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavBilling.setForeground(new java.awt.Color(200, 230, 225));
        btnNavBilling.setText("Billing");
        btnNavBilling.setHorizontalAlignment(2);
        btnNavBilling.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavBillingActionPerformed(evt);
            }
        });

        btnNavReports.setBackground(new java.awt.Color(14, 79, 74));
        btnNavReports.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavReports.setForeground(new java.awt.Color(200, 230, 225));
        btnNavReports.setText("Reports");
        btnNavReports.setHorizontalAlignment(2);
        btnNavReports.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavReportsActionPerformed(evt);
            }
        });

        btnNavUsers.setBackground(new java.awt.Color(14, 79, 74));
        btnNavUsers.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNavUsers.setForeground(new java.awt.Color(200, 230, 225));
        btnNavUsers.setText("User accounts");
        btnNavUsers.setHorizontalAlignment(2);
        btnNavUsers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavUsersActionPerformed(evt);
            }
        });

        lblUserName.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblUserName.setForeground(new java.awt.Color(255, 255, 255));
        lblUserName.setText("User");

        lblUserRole.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblUserRole.setForeground(new java.awt.Color(159, 211, 203));
        lblUserRole.setText("Role");

        btnNewWindow.setBackground(new java.awt.Color(26, 107, 100));
        btnNewWindow.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnNewWindow.setForeground(new java.awt.Color(255, 255, 255));
        btnNewWindow.setText("Sign in another user");
        btnNewWindow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNewWindowActionPerformed(evt);
            }
        });

        btnLogout.setBackground(new java.awt.Color(26, 107, 100));
        btnLogout.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setText("Sign out");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlSidebarLayout = new javax.swing.GroupLayout(pnlSidebar);
        pnlSidebar.setLayout(pnlSidebarLayout);
        pnlSidebarLayout.setHorizontalGroup(
            pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSidebarLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(lblHospital, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSidebarLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(lblHospitalSub, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSidebarLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(btnNavDashboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(14, 14, 14))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSidebarLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(btnNavPatients, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(14, 14, 14))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSidebarLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(btnNavDoctors, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(14, 14, 14))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSidebarLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(btnNavAppointments, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(14, 14, 14))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSidebarLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(btnNavQueue, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(14, 14, 14))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSidebarLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(btnNavConsultation, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(14, 14, 14))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSidebarLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(btnNavPharmacy, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(14, 14, 14))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSidebarLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(btnNavBilling, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(14, 14, 14))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSidebarLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(btnNavReports, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(14, 14, 14))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSidebarLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(btnNavUsers, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(14, 14, 14))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSidebarLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(lblUserName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSidebarLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(lblUserRole, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSidebarLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(btnNewWindow, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(14, 14, 14))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSidebarLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(btnLogout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(14, 14, 14))
        );
        pnlSidebarLayout.setVerticalGroup(
            pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSidebarLayout.createSequentialGroup()
                    .addGap(24, 24, 24)
                    .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblHospital, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblHospitalSub, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(26, 26, 26)
                    .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(btnNavDashboard, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(btnNavPatients, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(btnNavDoctors, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(btnNavAppointments, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(btnNavQueue, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(btnNavConsultation, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(btnNavPharmacy, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(btnNavBilling, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(btnNavReports, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(btnNavUsers, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblUserName, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblUserRole, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(btnNewWindow, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(6, 6, 6)
                    .addGroup(pnlSidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(btnLogout, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(18, 18, 18))
        );

        pnlMain.setBackground(new java.awt.Color(242, 247, 246));

        pnlHeader.setBackground(new java.awt.Color(242, 247, 246));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(30, 43, 42));
        lblTitle.setText("Dashboard");

        lblNotice.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNotice.setForeground(new java.awt.Color(46, 158, 91));
        lblNotice.setText(" ");

        lblToday.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblToday.setForeground(new java.awt.Color(107, 127, 124));
        lblToday.setText("Today");

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(107, 127, 124));
        lblSubtitle.setText("Hospital at a glance");

        javax.swing.GroupLayout pnlHeaderLayout = new javax.swing.GroupLayout(pnlHeader);
        pnlHeader.setLayout(pnlHeaderLayout);
        pnlHeaderLayout.setHorizontalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlHeaderLayout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(lblNotice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(lblToday, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(28, 28, 28))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlHeaderLayout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(lblSubtitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(28, 28, Short.MAX_VALUE))
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlHeaderLayout.createSequentialGroup()
                    .addGap(22, 22, 22)
                    .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblTitle, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblNotice, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblToday, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblSubtitle, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(10, 10, Short.MAX_VALUE))
        );

        pnlContent.setBackground(new java.awt.Color(242, 247, 246));
        pnlContent.setLayout(new java.awt.CardLayout());
        pnlMain.setLayout(new java.awt.BorderLayout());
        pnlMain.add(pnlHeader, java.awt.BorderLayout.PAGE_START);
        pnlMain.add(pnlContent, java.awt.BorderLayout.CENTER);

        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(pnlSidebar, java.awt.BorderLayout.LINE_START);
        getContentPane().add(pnlMain, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnNavDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavDashboardActionPerformed
        open("Dashboard");
    }//GEN-LAST:event_btnNavDashboardActionPerformed

    private void btnNavPatientsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavPatientsActionPerformed
        open("Patients");
    }//GEN-LAST:event_btnNavPatientsActionPerformed

    private void btnNavDoctorsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavDoctorsActionPerformed
        open("Doctors");
    }//GEN-LAST:event_btnNavDoctorsActionPerformed

    private void btnNavAppointmentsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavAppointmentsActionPerformed
        open("Appointments");
    }//GEN-LAST:event_btnNavAppointmentsActionPerformed

    private void btnNavQueueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavQueueActionPerformed
        open("Queue");
    }//GEN-LAST:event_btnNavQueueActionPerformed

    private void btnNavConsultationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavConsultationActionPerformed
        open("Consultation");
    }//GEN-LAST:event_btnNavConsultationActionPerformed

    private void btnNavPharmacyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavPharmacyActionPerformed
        open("Pharmacy");
    }//GEN-LAST:event_btnNavPharmacyActionPerformed

    private void btnNavBillingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavBillingActionPerformed
        open("Billing");
    }//GEN-LAST:event_btnNavBillingActionPerformed

    private void btnNavReportsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavReportsActionPerformed
        open("Reports");
    }//GEN-LAST:event_btnNavReportsActionPerformed

    private void btnNavUsersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavUsersActionPerformed
        open("Users");
    }//GEN-LAST:event_btnNavUsersActionPerformed

    private void btnNewWindowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNewWindowActionPerformed
        new LoginFrame().setVisible(true);
    }//GEN-LAST:event_btnNewWindowActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        if (Ui.confirm(this, "Sign out of " + session.getUser().getUsername() + "?")) {
            new LoginFrame().setVisible(true);
            dispose();
        }
    }//GEN-LAST:event_btnLogoutActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnNavAppointments;
    private javax.swing.JButton btnNavBilling;
    private javax.swing.JButton btnNavConsultation;
    private javax.swing.JButton btnNavDashboard;
    private javax.swing.JButton btnNavDoctors;
    private javax.swing.JButton btnNavPatients;
    private javax.swing.JButton btnNavPharmacy;
    private javax.swing.JButton btnNavQueue;
    private javax.swing.JButton btnNavReports;
    private javax.swing.JButton btnNavUsers;
    private javax.swing.JButton btnNewWindow;
    private javax.swing.JLabel lblHospital;
    private javax.swing.JLabel lblHospitalSub;
    private javax.swing.JLabel lblNotice;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblToday;
    private javax.swing.JLabel lblUserName;
    private javax.swing.JLabel lblUserRole;
    private javax.swing.JPanel pnlContent;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlMain;
    private javax.swing.JPanel pnlSidebar;
    // End of variables declaration//GEN-END:variables
}
