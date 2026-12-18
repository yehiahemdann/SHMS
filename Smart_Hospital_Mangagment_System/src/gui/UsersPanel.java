/*
 * Smart Hospital Management System - Programming II, Fall 2026
 * GUI form: open in NetBeans and use the Design tab to drag and drop components.
 */
package gui;

import gui.support.Refreshable;
import gui.support.Services;
import gui.support.Session;
import gui.support.Tables;
import gui.support.Theme;
import gui.support.Ui;
import java.util.ArrayList;
import java.util.List;
import model.User;
import model.UserRole;

/** Administrator screen for sign-in accounts and their roles. */
public class UsersPanel extends javax.swing.JPanel implements Refreshable {

    private final Session session;

    public UsersPanel(Session session) {
        this.session = session;
        initComponents();
        Theme.apply(this);
        cmbNewRole.setSelectedItem("RECEPTIONIST");
    }

    @Override
    public void refresh() {
        List<Object[]> rows = new ArrayList<>();
        for (User u : Services.users().getAllUsers()) {
            rows.add(new Object[]{u.getId(), u.getUsername(), u.getRole().name()});
        }
        Tables.fill(tblUsers, rows);
        lblUsersCount.setText(rows.size() + " accounts");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblUsersTitle = new javax.swing.JLabel();
        lblUsersCount = new javax.swing.JLabel();
        cardUsers = new javax.swing.JPanel();
        scrUsers = new javax.swing.JScrollPane();
        tblUsers = new javax.swing.JTable();
        cardNewUser = new javax.swing.JPanel();
        lblNewUser = new javax.swing.JLabel();
        lblNewUserSub = new javax.swing.JLabel();
        lblNewUsername = new javax.swing.JLabel();
        txtNewUsername = new javax.swing.JTextField();
        lblNewPassword = new javax.swing.JLabel();
        txtNewPassword = new javax.swing.JPasswordField();
        lblNewRole = new javax.swing.JLabel();
        cmbNewRole = new javax.swing.JComboBox<String>();
        btnCreateUser = new javax.swing.JButton();

        setBackground(new java.awt.Color(242, 247, 246));

        lblUsersTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblUsersTitle.setForeground(new java.awt.Color(30, 43, 42));
        lblUsersTitle.setText("Accounts");

        lblUsersCount.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblUsersCount.setForeground(new java.awt.Color(107, 127, 124));
        lblUsersCount.setText(" ");

        cardUsers.setBackground(new java.awt.Color(255, 255, 255));


        tblUsers.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Username", "Role"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrUsers.setViewportView(tblUsers);

        javax.swing.GroupLayout cardUsersLayout = new javax.swing.GroupLayout(cardUsers);
        cardUsers.setLayout(cardUsersLayout);
        cardUsersLayout.setHorizontalGroup(
            cardUsersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardUsersLayout.createSequentialGroup()
                    .addGap(4, 4, 4)
                    .addComponent(scrUsers, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(4, 4, 4))
        );
        cardUsersLayout.setVerticalGroup(
            cardUsersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardUsersLayout.createSequentialGroup()
                    .addGap(4, 4, 4)
                    .addGroup(cardUsersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(scrUsers, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 420, Short.MAX_VALUE))
                    .addGap(6, 6, 6))
        );

        cardNewUser.setBackground(new java.awt.Color(255, 255, 255));

        lblNewUser.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblNewUser.setForeground(new java.awt.Color(30, 43, 42));
        lblNewUser.setText("New account");

        lblNewUserSub.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblNewUserSub.setForeground(new java.awt.Color(107, 127, 124));
        lblNewUserSub.setText("Usernames must be unique");

        lblNewUsername.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblNewUsername.setForeground(new java.awt.Color(107, 127, 124));
        lblNewUsername.setText("Username");

        txtNewUsername.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNewUsername.setForeground(new java.awt.Color(30, 43, 42));

        lblNewPassword.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblNewPassword.setForeground(new java.awt.Color(107, 127, 124));
        lblNewPassword.setText("Password (at least 6 characters)");

        txtNewPassword.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtNewPassword.setForeground(new java.awt.Color(30, 43, 42));

        lblNewRole.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblNewRole.setForeground(new java.awt.Color(107, 127, 124));
        lblNewRole.setText("Role");

        cmbNewRole.setBackground(new java.awt.Color(255, 255, 255));
        cmbNewRole.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbNewRole.setForeground(new java.awt.Color(30, 43, 42));
        cmbNewRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ADMINISTRATOR", "RECEPTIONIST", "DOCTOR", "PHARMACIST", "ACCOUNTANT" }));

        btnCreateUser.setBackground(new java.awt.Color(15, 148, 136));
        btnCreateUser.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCreateUser.setForeground(new java.awt.Color(255, 255, 255));
        btnCreateUser.setText("Create account");
        btnCreateUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCreateUserActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout cardNewUserLayout = new javax.swing.GroupLayout(cardNewUser);
        cardNewUser.setLayout(cardNewUserLayout);
        cardNewUserLayout.setHorizontalGroup(
            cardNewUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewUserLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(lblNewUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewUserLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(lblNewUserSub, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewUserLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(lblNewUsername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewUserLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(txtNewUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewUserLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(lblNewPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewUserLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(txtNewPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewUserLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(lblNewRole, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewUserLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(cmbNewRole, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewUserLayout.createSequentialGroup()
                    .addGap(20, 20, 20)
                    .addComponent(btnCreateUser, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, Short.MAX_VALUE))
        );
        cardNewUserLayout.setVerticalGroup(
            cardNewUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, cardNewUserLayout.createSequentialGroup()
                    .addGap(18, 18, 18)
                    .addGroup(cardNewUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblNewUser, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(2, 2, 2)
                    .addGroup(cardNewUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblNewUserSub, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(16, 16, 16)
                    .addGroup(cardNewUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblNewUsername, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardNewUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(txtNewUsername, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(cardNewUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblNewPassword, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardNewUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(txtNewPassword, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(cardNewUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblNewRole, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(5, 5, 5)
                    .addGroup(cardNewUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(cmbNewRole, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(18, 18, 18)
                    .addGroup(cardNewUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(btnCreateUser, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(18, 18, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(lblUsersTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(10, 10, 10)
                    .addComponent(lblUsersCount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(28, 28, Short.MAX_VALUE))
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(28, 28, 28)
                    .addComponent(cardUsers, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(16, 16, 16)
                    .addComponent(cardNewUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(28, 28, 28))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addGap(8, 8, 8)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                        .addComponent(lblUsersTitle, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblUsersCount, javax.swing.GroupLayout.Alignment.CENTER, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(12, 12, 12)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(cardUsers, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 420, Short.MAX_VALUE)
                        .addComponent(cardNewUser, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnCreateUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateUserActionPerformed
        String password = new String(txtNewPassword.getPassword());
        if (Ui.run(this, () -> {
            session.require("create accounts", UserRole.ADMINISTRATOR);
            if (password.length() < 6) {
                throw new IllegalArgumentException("The password must have at least 6 characters.");
            }
            Services.users().addUser(txtNewUsername.getText(), password,
                    UserRole.valueOf(cmbNewRole.getSelectedItem().toString()));
        })) {
            Ui.success(this, "Account " + txtNewUsername.getText().trim() + " created.");
            txtNewUsername.setText("");
            txtNewPassword.setText("");
            refresh();
        }
    }//GEN-LAST:event_btnCreateUserActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCreateUser;
    private javax.swing.JPanel cardNewUser;
    private javax.swing.JPanel cardUsers;
    private javax.swing.JComboBox<String> cmbNewRole;
    private javax.swing.JLabel lblNewPassword;
    private javax.swing.JLabel lblNewRole;
    private javax.swing.JLabel lblNewUser;
    private javax.swing.JLabel lblNewUserSub;
    private javax.swing.JLabel lblNewUsername;
    private javax.swing.JLabel lblUsersCount;
    private javax.swing.JLabel lblUsersTitle;
    private javax.swing.JScrollPane scrUsers;
    private javax.swing.JTable tblUsers;
    private javax.swing.JPasswordField txtNewPassword;
    private javax.swing.JTextField txtNewUsername;
    // End of variables declaration//GEN-END:variables
}
