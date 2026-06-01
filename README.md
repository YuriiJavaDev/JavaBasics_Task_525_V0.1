# Component Event Interaction: Layout Sidebar Integration (JavaBasics_Task_525_V0.1)

## 📖 Description
In corporate system dashboard architectures, modern desktop screens require localized telemetry zones or status sidebars positioned on peripheral boundaries to continually feed server metrics back to active operators. This project extends the pre-existing input form layout framework by utilizing the unallocated **`BorderLayout.EAST`** geographical boundary. By nesting a secondary structured panel inside this eastern zone operating on a rigid **`GridLayout`** coordinate scheme, the interface hosts a clear status matrix grid. This grid maps static operational descriptors against real-time system metrics via aligned multi-label configuration blocks.

## 📋 Requirements Compliance
- **Peripheral Extension (`EAST`)**: Deployed a dedicated status panel infrastructure into the eastern window coordinate boundary.
- **Tabular Alignment (`GridLayout`)**: Structured system metrics into a predictable, clean `3x2` key-value matrix grid.
- **Isolated Component Mapping**: Used dedicated independent `JLabel` objects for every distinct system property and state indicator.
- **Hierarchical Layout Cleanliness**: Kept the design modular by keeping form elements and telemetry data in separate, well-organized panels.

## 🚀 Architectural Stack
- Java 17+ (Java AWT Layout Managers, Java Swing)

## 🏗️ Implementation Details
- **SidebarLayout**: Comprehensive framing window organizing nested form elements, headers, footers, and grid sidebar layers.

## 📋 Expected result
- **Left/Center Area**: Clean login credentials form fields with wrapping functionality.
- **Right Sidebar (`EAST`)**: An aligned tabular layout block displaying system parameters:
```text
Server: Active
Users:  5
Mode:   Admin
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_525/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── SidebarLayout.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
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

public class SidebarLayout extends JFrame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SidebarLayout app = new SidebarLayout();
            app.setVisible(true);
        });
    }

    public SidebarLayout() {
        super("Extended Login & Status Dashboard");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 200);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Login System", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(titleLabel, BorderLayout.NORTH);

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

        JPanel sidebarPanel = new JPanel(new GridLayout(3, 2, 10, 5));
        sidebarPanel.setBorder(BorderFactory.createTitledBorder("System Status"));

        sidebarPanel.add(new JLabel("Server:"));
        JLabel serverValue = new JLabel("Active");
        serverValue.setForeground(new Color(0, 150, 0));
        sidebarPanel.add(serverValue);

        sidebarPanel.add(new JLabel("Users:"));
        sidebarPanel.add(new JLabel("5"));

        sidebarPanel.add(new JLabel("Mode:"));
        sidebarPanel.add(new JLabel("Admin"));

        add(sidebarPanel, BorderLayout.EAST);

        JLabel statusLabel = new JLabel("Status: Not logged in", JLabel.LEFT);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        add(statusLabel, BorderLayout.SOUTH);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
