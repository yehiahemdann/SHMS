/*
 * Smart Hospital Management System - Programming II, Fall 2026
 * GUI form: open in NetBeans and use the Design tab to drag and drop components.
 */
package gui;

import gui.support.Formats;
import gui.support.Refreshable;
import gui.support.Services;
import gui.support.Session;
import gui.support.Tables;
import gui.support.Theme;
import gui.support.Ui;
import java.util.ArrayList;
import java.util.List;
import model.Department;
import model.Doctor;
import model.UserRole;
import service.DoctorService;

/** Administrator screen for doctors (hours, fees, active state) and departments. */
public class DoctorsPanel extends javax.swing.JPanel implements Refreshable {

    private final Session session;

    public DoctorsPanel(Session session) {
        this.session = session;
        initComponents();
        Theme.apply(this);
        Tables.widths(tblDoctors, 110, 160, 130, 170, 110, 70, 90, 80);
    }

    @Override
    public void refresh() {
        DoctorService service = Services.doctors();
        List<Object[]> rows = new ArrayList<>();
        for (Doctor d : service.getAllDoctors()) {
            rows.add(new Object[]{d.getId(), d.getName(), d.getDepartment(), d.getSpecialty(),
                Formats.time(d.getWorkStart()) + " - " + Formats.time(d.getWorkEnd()),
                d.getAppointmentDurationMinutes(), Formats.money(d.getConsultationFee()),
                d.isActive() ? "ACTIVE" : "INACTIVE"});
        }
        Tables.fill(tblDoctors, rows);
        lblDoctorsCount.setText(rows.isEmpty() ? "No doctors yet" : rows.size() + " doctors");
        List<Object[]> deps = new ArrayList<>();
        for (Department dep : service.getAllDepartments()) {
            int all = 0, active = 0;
            for (Doctor d : service.getAllDoctors()) {
                if (dep.getName().equalsIgnoreCase(d.getDepartment())) {
                    all++;
                    active += d.isActive() ? 1 : 0;
                }
            }
            deps.add(new Object[]{dep.getId(), dep.getName(), all, active});
        }
        Tables.fill(tblDepartments, deps);
    }

    private java.awt.Frame owner() {
        return (java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this);
    }

    private Doctor selectedDoctor() {
        String id = Tables.selected(tblDoctors, 0);
        if (id == null) {
            Ui.warn(this, "Select a doctor in the table first.");
            return null;
        }
        return Services.doctors().findDoctorById(id);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblDoctorsTitle = new javax.swing.JLabel();
        lblDoctorsCount = new javax.swing.JLabel();
        btnDeactivate = new javax.swing.JButton();
        btnEditDoctor = new javax.swing.JButton();
        btnAddDoctor = new javax.swing.JButton();
        cardDoctors = new javax.swing.JPanel();
        scrDoctors = new javax.swing.JScrollPane();
        tblDoctors = new javax.swing.JTable();
        lblDepartmentsTitle = new javax.swing.JLabel();
        lblDepartmentName = new javax.swing.JLabel();
        txtDepartment = new javax.swing.JTextField();
        btnRenameDepartment = new javax.swing.JButton();
        btnAddDepartment = new javax.swing.JButton();
        cardDepartments = new javax.swing.JPanel();
        scrDepartments = new javax.swing.JScrollPane();
        tblDepartments = new javax.swing.JTable();

        setBackground(new java.awt.Color(242, 247, 246));

        lblDoctorsTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblDoctorsTitle.setForeground(new java.awt.Color(30, 43, 42));
        lblDoctorsTitle.setText("Doctors");

        lblDoctorsCount.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblDoctorsCount.setForeground(new java.awt.Color(107, 127, 124));
        lblDoctorsCount.setText(" ");

        btnDeactivate.setBackground(new java.awt.Color(251, 234, 234));
        btnDeactivate.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnDeactivate.setForeground(new java.awt.Color(192, 58, 58));
        btnDeactivate.setText("Deactivate");
        btnDeactivate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeactivateActionPerformed(evt);
            }
        });

        btnEditDoctor.setBackground(new java.awt.Color(230, 245, 242));
        btnEditDoctor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnEditDoctor.setForeground(new java.awt.Color(11, 118, 108));
        btnEditDoctor.setText("Edit");
        btnEditDoctor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditDoctorActionPerformed(evt);
            }
        });

        btnAddDoctor.setBackground(new java.awt.Color(15, 148, 136));
        btnAddDoctor.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnAddDoctor.setForeground(new java.awt.Color(255, 255, 255));
        btnAddDoctor.setText("+  Add doctor");
        btnAddDoctor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddDoctorActionPerformed(evt);
            }
        });

        cardDoctors.setBackground(new java.awt.Color(255, 255, 255));


        tblDoctors.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Name", "Department", "Specialty", "Working hours", "Slot (min)", "Fee", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblDoctors.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblDoctorsMouseClicked(evt);
            }
        });
        scrDoctors.setViewportView(tblDoctors);

        javax.swing.GroupLayout cardDoctorsLayout = new javax.swing.GroupLayout(cardDoctors);
        cardDoctors.setLayout(cardDoctorsLayout);
        cardDoctorsLayout.setHorizontalGroup(
            cardDoctorsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardDoctorsLayout.createSequentialGroup()
                    .addGap(4, 4, 4)
                    .addComponent(scrDoctors, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(4, 4, 4))
        );
        cardDoctorsLayout.setVerticalGroup(
            cardDoctorsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardDoctorsLayout.createSequentialGroup()
                    .addGap(4, 4, 4)
                    .addGroup(cardDoctorsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrDoctors, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE))
                    .addGap(6, 6, 6))
        );

        lblDepartmentsTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblDepartmentsTitle.setForeground(new java.awt.Color(30, 43, 42));
        lblDepartmentsTitle.setText("Departments");

        lblDepartmentName.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblDepartmentName.setForeground(new java.awt.Color(107, 127, 124));
        lblDepartmentName.setText("Name");

        txtDepartment.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtDepartment.setForeground(new java.awt.Color(30, 43, 42));

        btnRenameDepartment.setBackground(new java.awt.Color(230, 245, 242));
        btnRenameDepartment.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnRenameDepartment.setForeground(new java.awt.Color(11, 118, 108));
        btnRenameDepartment.setText("Rename selected");
        btnRenameDepartment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRenameDepartmentActionPerformed(evt);
            }
        });

        btnAddDepartment.setBackground(new java.awt.Color(15, 148, 136));
        btnAddDepartment.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnAddDepartment.setForeground(new java.awt.Color(255, 255, 255));
        btnAddDepartment.setText("+  Add department");
        btnAddDepartment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddDepartmentActionPerformed(evt);
            }
        });

        cardDepartments.setBackground(new java.awt.Color(255, 255, 255));


        tblDepartments.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Department", "Doctors", "Active doctors"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblDepartments.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblDepartmentsMouseClicked(evt);
            }
        });
        scrDepartments.setViewportView(tblDepartments);

        javax.swing.GroupLayout cardDepartmentsLayout = new javax.swing.GroupLayout(cardDepartments);
        cardDepartments.setLayout(cardDepartmentsLayout);
        cardDepartmentsLayout.setHorizontalGroup(
            cardDepartmentsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardDepartmentsLayout.createSequentialGroup()
                    .addGap(4, 4, 4)
                    .addComponent(scrDepartments, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(4, 4, 4))
        );
        cardDepartmentsLayout.setVerticalGroup(
            cardDepartmentsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardDepartmentsLayout.createSequentialGroup()
                    .addGap(4, 4, 4)
                    .addGroup(cardDepartmentsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrDepartments, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE))
                    .addGap(6, 6, 6))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(lblDoctorsTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(10, 10, 10)
                    .addComponent(lblDoctorsCount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(btnDeactivate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnEditDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnAddDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(28, 28, 28))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(cardDoctors, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(28, 28, 28))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(lblDepartmentsTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(lblDepartmentName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(txtDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnRenameDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnAddDepartment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(28, 28, 28))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(cardDepartments, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(28, 28, 28))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblDoctorsTitle, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblDoctorsCount, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnDeactivate, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnEditDoctor, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnAddDoctor, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(cardDoctors, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE))
                    .addGap(22, 22, 22)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblDepartmentsTitle, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblDepartmentName, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtDepartment, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnRenameDepartment, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnAddDepartment, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(cardDepartments, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddDoctorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddDoctorActionPerformed
        if (!Ui.run(this, () -> session.require("add doctors", UserRole.ADMINISTRATOR))) {
            return;
        }
        DoctorDialog dialog = new DoctorDialog(owner(), null);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            refresh();
            Ui.success(this, "Doctor added.");
        }
    }//GEN-LAST:event_btnAddDoctorActionPerformed

    private void btnEditDoctorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditDoctorActionPerformed
        Doctor d = selectedDoctor();
        if (d == null) {
            return;
        }
        DoctorDialog dialog = new DoctorDialog(owner(), d);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            refresh();
            Ui.success(this, "Doctor details saved.");
        }
    }//GEN-LAST:event_btnEditDoctorActionPerformed

    private void btnDeactivateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeactivateActionPerformed
        Doctor d = selectedDoctor();
        if (d == null) {
            return;
        }
        if (!d.isActive()) {
            Ui.warn(this, "Dr. " + d.getName() + " is already inactive.");
            return;
        }
        if (Ui.confirm(this, "Deactivate Dr. " + d.getName() + "? New appointments cannot be booked with this doctor.")
                && Ui.run(this, () -> Services.doctors().deactivateDoctor(d.getId()))) {
            refresh();
            Ui.success(this, "Dr. " + d.getName() + " was deactivated.");
        }
    }//GEN-LAST:event_btnDeactivateActionPerformed

    private void tblDoctorsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblDoctorsMouseClicked
        if (evt.getClickCount() == 2) {
            btnEditDoctorActionPerformed(null);
        }
    }//GEN-LAST:event_tblDoctorsMouseClicked

    private void btnAddDepartmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddDepartmentActionPerformed
        if (Ui.run(this, () -> Services.doctors().addDepartment(txtDepartment.getText()))) {
            Ui.success(this, "Department " + txtDepartment.getText().trim() + " added.");
            txtDepartment.setText("");
            refresh();
        }
    }//GEN-LAST:event_btnAddDepartmentActionPerformed

    private void btnRenameDepartmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRenameDepartmentActionPerformed
        String id = Tables.selected(tblDepartments, 0);
        if (id == null) {
            Ui.warn(this, "Select a department in the table, type the new name, then click Rename.");
            return;
        }
        if (Ui.run(this, () -> {
            if (!Services.doctors().renameDepartment(id, txtDepartment.getText())) {
                throw new IllegalArgumentException("This department no longer exists.");
            }
        })) {
            Ui.success(this, "Department renamed (its doctors were updated too).");
            txtDepartment.setText("");
            refresh();
        }
    }//GEN-LAST:event_btnRenameDepartmentActionPerformed

    private void tblDepartmentsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblDepartmentsMouseClicked
        String name = Tables.selected(tblDepartments, 1);
        if (name != null) {
            txtDepartment.setText(name);
        }
    }//GEN-LAST:event_tblDepartmentsMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddDepartment;
    private javax.swing.JButton btnAddDoctor;
    private javax.swing.JButton btnDeactivate;
    private javax.swing.JButton btnEditDoctor;
    private javax.swing.JButton btnRenameDepartment;
    private javax.swing.JPanel cardDepartments;
    private javax.swing.JPanel cardDoctors;
    private javax.swing.JLabel lblDepartmentName;
    private javax.swing.JLabel lblDepartmentsTitle;
    private javax.swing.JLabel lblDoctorsCount;
    private javax.swing.JLabel lblDoctorsTitle;
    private javax.swing.JScrollPane scrDepartments;
    private javax.swing.JScrollPane scrDoctors;
    private javax.swing.JTable tblDepartments;
    private javax.swing.JTable tblDoctors;
    private javax.swing.JTextField txtDepartment;
    // End of variables declaration//GEN-END:variables
}
