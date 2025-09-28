package main.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import main.model.JournalEntry;
import main.util.FileManager;
import java.util.List;

public class JournalApp extends JFrame implements ActionListener {
    private JTextField titleField;
    private JTextArea contentArea;
    private JButton saveButton, viewButton;

    public JournalApp() {
        setTitle("Daily Journal App");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Input Panel
        JPanel inputPanel = new JPanel(new BorderLayout());
        titleField = new JTextField();
        contentArea = new JTextArea(10, 30);
        contentArea.setLineWrap(true);
        inputPanel.add(new JLabel("Title:"), BorderLayout.NORTH);
        inputPanel.add(titleField, BorderLayout.CENTER);
        inputPanel.add(new JScrollPane(contentArea), BorderLayout.SOUTH);

        // Button Panel
        JPanel buttonPanel = new JPanel();
        saveButton = new JButton("Save Entry");
        viewButton = new JButton("View All");
        saveButton.addActionListener(this);
        viewButton.addActionListener(this);
        buttonPanel.add(saveButton);
        buttonPanel.add(viewButton);

        add(inputPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == saveButton) {
                String title = titleField.getText().trim();
                String content = contentArea.getText().trim();
                if (title.isEmpty() || content.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please fill both fields!");
                    return;
                }
                JournalEntry entry = new JournalEntry(title, content);
                FileManager.saveEntry(entry);
                JOptionPane.showMessageDialog(this, "Entry saved successfully!");
                titleField.setText("");
                contentArea.setText("");
            } else if (e.getSource() == viewButton) {
                List<String> entries = FileManager.loadEntries();
                if (entries.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "No entries found!");
                } else {
                    JTextArea displayArea = new JTextArea(entries.get(0));
                    displayArea.setEditable(false);
                    JScrollPane scroll = new JScrollPane(displayArea);
                    scroll.setPreferredSize(new Dimension(400, 300));
                    JOptionPane.showMessageDialog(this, scroll, "All Journal Entries", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
