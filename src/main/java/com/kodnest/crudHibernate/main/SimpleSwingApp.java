package com.kodnest.crudHibernate.main;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class SimpleSwingApp extends JFrame {

    private JTextField nameField;
    private JTextField salaryField;
    private DefaultTableModel model;

    public SimpleSwingApp() {
        setTitle("Employee Form (Pure Swing)");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Top panel inputs
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField(10);
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Salary:"));
        salaryField = new JTextField(10);
        inputPanel.add(salaryField);

        JButton addButton = new JButton("Add");
        inputPanel.add(addButton);

        // Table
        model = new DefaultTableModel(new String[]{"Name", "Salary"}, 0);
        JTable table = new JTable(model);

        // Add row on button click
        addButton.addActionListener(e -> addEmployee());

        // Layout
        setLayout(new BorderLayout());
        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void addEmployee() {
        String name = nameField.getText().trim();
        String salary = salaryField.getText().trim();

        if (name.isEmpty() || salary.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter both fields");
            return;
        }

        try {
            double sal = Double.parseDouble(salary);
            model.addRow(new Object[]{name, sal});
            nameField.setText("");
            salaryField.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid salary");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SimpleSwingApp().setVisible(true));
    }
}
