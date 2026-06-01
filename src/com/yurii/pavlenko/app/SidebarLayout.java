package com.yurii.pavlenko.app;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

/**
 * Custom frame architecture isolating multidirectional composite layout nesting profiles.
 */
public class SidebarLayout extends JFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SidebarLayout app = new SidebarLayout();
            app.setVisible(true);
        });
    }

    /**
     * Constructs the window layout architecture and nests specialized multi-layout grid components.
     */
    public SidebarLayout() {
        super("Extended Login & Status Dashboard");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 200);
        setLocationRelativeTo(null);

        // Enforce explicit BorderLayout onto the frame root layer
        setLayout(new BorderLayout());

        // Configuration for the NORTH zone: Header Text
        JLabel titleLabel = new JLabel("Login System", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(titleLabel, BorderLayout.NORTH);

        // Configuration for the CENTER zone: Inline FlowLayout Input Form
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 25));

        JLabel userLabel = new JLabel("Username");
        JTextField userField = new JTextField(10);

        JLabel passLabel = new JLabel("Password");
        JPasswordField passField = new JPasswordField(10);

        JButton loginButton = new JButton("Login");

        formPanel.add(userLabel);
        formPanel.add(userField);
        formPanel.add(passLabel);
        formPanel.add(passField);
        formPanel.add(loginButton);

        add(formPanel, BorderLayout.CENTER);

        // Configuration for the EAST zone: Aligned Telemetry Sidebar Panel
        // Create a grid layout with 3 rows, 2 columns, and clean structural padding gaps
        JPanel sidebarPanel = new JPanel(new GridLayout(3, 2, 10, 5));
        sidebarPanel.setBorder(BorderFactory.createTitledBorder("System Status"));

        // Populate telemetry grid matrix rows using separate explicit JLabels
        sidebarPanel.add(new JLabel("Server:"));
        JLabel serverValue = new JLabel("Active");
        serverValue.setForeground(new Color(0, 150, 0)); // Clean green indicator text
        sidebarPanel.add(serverValue);

        sidebarPanel.add(new JLabel("Users:"));
        sidebarPanel.add(new JLabel("5"));

        sidebarPanel.add(new JLabel("Mode:"));
        sidebarPanel.add(new JLabel("Admin"));

        // Mount the completed nested grid sidebar into the eastern frame coordinate zone
        add(sidebarPanel, BorderLayout.EAST);

        // Configuration for the SOUTH zone: Status Monitor
        JLabel statusLabel = new JLabel("Status: Not logged in", JLabel.LEFT);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        add(statusLabel, BorderLayout.SOUTH);
    }
}