/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import gui.LoginFrame;
import gui.support.Theme;

/**
 * Starts the Smart Hospital Management System.
 *
 * @author YEHIA
 */
public class Main {

    public static void main(String[] args) {
        DataSeeder.seedIfEmpty();
        java.awt.EventQueue.invokeLater(() -> {
            Theme.install();
            new LoginFrame().setVisible(true);
        });
    }
}
