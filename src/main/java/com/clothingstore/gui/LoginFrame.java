/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.clothingstore.gui;

import com.clothingstore.database.UserDAO;
import com.clothingstore.model.Manager;
import com.clothingstore.model.User;
import com.clothingstore.util.UIStyle;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;


/**
 * Provides the login interface for the Clothing Store Management System.
 * Allows users to enter their credentials and access the system
 * according to their assigned roles.
 *
 * @author Najah
 */
public class LoginFrame extends javax.swing.JFrame {
    
  // COMPONENTS

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;


   
    
    
    /**
     * CONSTRUCTOR
     * Creates and initializes the login window.
     * Sets up the window settings, login panel, input fields,
     * and login button.
     */

    public LoginFrame() {

        // Window Settings

        setTitle("Clothing Store - Login");
        setSize(500, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);


        // Main Panel

        JPanel mainPanel = new JPanel();

        mainPanel.setBackground(UIStyle.BACKGROUND);
        mainPanel.setLayout(new GridBagLayout());


        // Login Card

        JPanel card = new JPanel();

        card.setBackground(UIStyle.WHITE);
        card.setPreferredSize(new Dimension(350, 320));

        card.setLayout(new GridLayout(7, 1, 10, 8));

        card.setBorder(
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );


        // Title

        JLabel title = new JLabel("Clothing Store");

        UIStyle.styleTitle(title);


        JLabel subtitle = new JLabel("Management System");

        subtitle.setFont(UIStyle.NORMAL_FONT);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);


        // Username

        JLabel usernameLabel = new JLabel("Username:");

        usernameLabel.setFont(UIStyle.LABEL_FONT);

        usernameField = new JTextField();

        UIStyle.styleTextField(usernameField);


        // Password

        JLabel passwordLabel = new JLabel("Password:");

        passwordLabel.setFont(UIStyle.LABEL_FONT);

        passwordField = new JPasswordField();

        UIStyle.stylePasswordField(passwordField);


        // Login Button

        loginButton = new JButton("LOGIN");

        UIStyle.styleButton(loginButton);


        // Login Button Action

        loginButton.addActionListener(e -> login());


        // Add Components

        card.add(title);
        card.add(subtitle);
        card.add(usernameLabel);
        card.add(usernameField);
        card.add(passwordLabel);
        card.add(passwordField);
        card.add(loginButton);


        mainPanel.add(card);

        add(mainPanel);
    }


      /**
     * Validates the entered login credentials and authenticates
     * the user through the database.
     * Opens the appropriate interface depending on the user's role.
     */

    private void login() {

        String username = usernameField.getText().trim();

        String password = new String(
                passwordField.getPassword()
        );


        // Check Empty Fields

        if (username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password.",
                    "Login Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }


        // Check User In Database

        UserDAO userDAO = new UserDAO();

        User user = userDAO.login(username, password);


        // Check Login Result

        if (user == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );

            passwordField.setText("");

            return;
        }


        // Check User Role

        if (user instanceof Manager) {

            String role = userDAO.getUserRole(user.getUsername());

            AdminFrame adminFrame =
                    new AdminFrame(user.getUsername(), role);

            adminFrame.setVisible(true);

            this.dispose();

            }

         else {

                String role = userDAO.getUserRole(user.getUsername());

                JOptionPane.showMessageDialog(
                        this,
                        "Welcome Employee: " + user.getUsername(),
                        "Login Successful",
                        JOptionPane.INFORMATION_MESSAGE
                );

                EmployeeFrame employeeFrame =
                        new EmployeeFrame(user.getUsername(), role);

                employeeFrame.setVisible(true);

                this.dispose();
                 }

    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Clothing Store - Login");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    
    
   /**
     * Starts the application and displays the login window.
     *
     * @param args command-line arguments
     */ 
   public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
