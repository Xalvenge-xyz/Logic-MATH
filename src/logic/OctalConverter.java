package logic;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class OctalConverter extends JFrame implements ActionListener {
    private JComboBox<String> fromBox;
    private JTextField inputField, outputField;
    private JButton convertButton, clearButton;

    public OctalConverter() {
        setTitle("Binary · Decimal · Hex to Octal Converter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 220);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        String[] systems = {"Binary", "Decimal", "Hexadecimal"};
        fromBox = new JComboBox<>(systems);
        inputField = new JTextField(15);
        outputField = new JTextField(15);
        outputField.setEditable(false);

        convertButton = new JButton("Convert to Octal");
        clearButton = new JButton("Clear");

        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("From:"), gbc);
        gbc.gridx = 1;
        add(fromBox, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Input:"), gbc);
        gbc.gridx = 1;
        add(inputField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        add(new JLabel("Octal Output:"), gbc);
        gbc.gridx = 1;
        add(outputField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        add(convertButton, gbc);
        gbc.gridx = 1;
        add(clearButton, gbc);

        convertButton.addActionListener(this);
        clearButton.addActionListener(e -> {
            inputField.setText("");
            outputField.setText("");
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String from = (String) fromBox.getSelectedItem();
        String input = inputField.getText().trim();

        try {
            int decimalValue = 0;

            // Convert to decimal first
            switch (from) {
                case "Binary":
                    decimalValue = Integer.parseInt(input, 2);
                    break;
                case "Decimal":
                    decimalValue = Integer.parseInt(input);
                    break;
                case "Hexadecimal":
                    decimalValue = Integer.parseInt(input, 16);
                    break;
            }

            // Convert decimal to octal
            String octalValue = Integer.toOctalString(decimalValue);
            outputField.setText(octalValue);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input for " + from + " format!",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new OctalConverter().setVisible(true));
    }
}
