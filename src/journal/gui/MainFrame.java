package journal.gui;

import journal.model.JournalEntry;
import journal.util.FileHandler;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;  // Covers layouts and components
import java.util.List;  // For loadEntries

// Remove: import java.util.Enumeration;  (unused)
// Remove: import java.awt.event.ActionEvent;  (lambdas don't need it)
// Remove: import java.awt.event.ActionListener;  (lambdas don't need it)

// Rest of MainFrame.java stays the same...

/**
 * Main application frame with entry list, new/edit/delete buttons.
 */
public class MainFrame extends JFrame {
    private JList<JournalEntry> entryList;
    private DefaultListModel<JournalEntry> listModel;
    private FileHandler fileHandler = new FileHandler();
    private JButton newButton, editButton, deleteButton;

    public MainFrame() {
        setTitle("Daily Journal App");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Set Nimbus look and feel for aesthetics
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }
        SwingUtilities.updateComponentTreeUI(this);

        listModel = new DefaultListModel<>();
        loadEntries();

        entryList = new JList<>(listModel);
        entryList.setCellRenderer(new EntryRenderer());
        entryList.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                editButton.setEnabled(!e.getValueIsAdjusting());
                deleteButton.setEnabled(!e.getValueIsAdjusting());
            }
        });

        JScrollPane scrollPane = new JScrollPane(entryList);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        newButton = new JButton("New Entry");
        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");

        newButton.addActionListener(e -> newEntry());
        editButton.addActionListener(e -> editEntry());
        deleteButton.addActionListener(e -> deleteEntry());

        editButton.setEnabled(false);
        deleteButton.setEnabled(false);

        buttonPanel.add(newButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void loadEntries() {
        try {
            List<JournalEntry> entries = fileHandler.loadEntries();
            listModel.clear();
            for (JournalEntry entry : entries) {
                listModel.addElement(entry);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Failed to load entries: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void newEntry() {
        JournalEntry entry = new EntryEditor(this).showEditor(null);
        if (entry != null) {
            listModel.addElement(entry);
            fileHandler.saveEntries(listModel.elements());
        }
    }

    private void editEntry() {
        JournalEntry selected = entryList.getSelectedValue();
        if (selected != null) {
            JournalEntry updated = new EntryEditor(this).showEditor(selected);
            if (updated != null) {
                int index = listModel.indexOf(selected);
                listModel.set(index, updated);
                fileHandler.saveEntries(listModel.elements());
            }
        }
    }

    private void deleteEntry() {
        JournalEntry selected = entryList.getSelectedValue();
        if (selected != null && JOptionPane.showConfirmDialog(this, "Delete entry for " + selected.getDate() + "?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            listModel.removeElement(selected);
            fileHandler.saveEntries(listModel.elements());
        }
    }

    // Simple renderer for list items
    private static class EntryRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            if (value instanceof JournalEntry) {
                setText(((JournalEntry) value).getDate().toString());
            }
            return this;
        }
    }
}