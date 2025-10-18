package journal.gui;

import journal.model.JournalEntry;
import journal.util.FileHandler;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.util.List;  // Added for List<JournalEntry>

/**
 * Main application frame with entry list, new/edit/delete buttons, and search bar.
 * Aesthetic updates: Pastel purple background, pastel blue buttons, pastel yellow entry shades.
 */
public class MainFrame extends JFrame {
    private JList<JournalEntry> entryList;
    private DefaultListModel<JournalEntry> listModel;
    private DefaultListModel<JournalEntry> fullListModel;  // Holds all entries for filtering
    private FileHandler fileHandler = new FileHandler();
    private JButton newButton, editButton, deleteButton;
    private JTextField searchField;  // Search input
    private JButton clearSearchButton;  // Clear search

    // Aesthetic Colors
    private static final Color PASTEL_PURPLE = Color.decode("#E6E6FA");  // Lavender for background
    private static final Color PASTEL_BLUE = Color.decode("#B0E0E6");     // Powder Blue for buttons
    private static final Color PASTEL_YELLOW = Color.decode("#FFFFE0");   // Light Yellow for entries

    public MainFrame() {
        setTitle("Daily Journal App");
        setSize(700, 500);  // Slightly wider for search bar
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Set Nimbus look and feel for aesthetics (optional, but enhances)
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }
        SwingUtilities.updateComponentTreeUI(this);

        // Set main background to pastel purple
        getContentPane().setBackground(PASTEL_PURPLE);

        // Search panel at top
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(PASTEL_PURPLE);
        searchPanel.add(new JLabel("Search by Title: "));
        searchField = new JTextField(20);
        clearSearchButton = new JButton("Clear");
        searchPanel.add(searchField);
        searchPanel.add(clearSearchButton);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Style search field
        searchField.setBackground(Color.WHITE);
        searchField.setBorder(BorderFactory.createLineBorder(PASTEL_BLUE, 1));

        // Style clear button to pastel blue
        styleButton(clearSearchButton);

        listModel = new DefaultListModel<>();
        fullListModel = new DefaultListModel<>();  // Full backup
        loadEntries();

        entryList = new JList<>(listModel);
        entryList.setCellRenderer(new EntryRenderer());
        entryList.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                editButton.setEnabled(!e.getValueIsAdjusting() && entryList.getSelectedValue() != null);
                deleteButton.setEnabled(!e.getValueIsAdjusting() && entryList.getSelectedValue() != null);
            }
        });

        JScrollPane scrollPane = new JScrollPane(entryList);
        scrollPane.setBackground(PASTEL_PURPLE);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(PASTEL_PURPLE);
        newButton = new JButton("New Entry");
        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");

        // Style all buttons to pastel blue
        styleButton(newButton);
        styleButton(editButton);
        styleButton(deleteButton);

        newButton.addActionListener(e -> newEntry());
        editButton.addActionListener(e -> editEntry());
        deleteButton.addActionListener(e -> deleteEntry());

        editButton.setEnabled(false);
        deleteButton.setEnabled(false);

        buttonPanel.add(newButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        // Layout: Search at top, list center, buttons bottom
        add(searchPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Search functionality
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filterEntries();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filterEntries();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                filterEntries();
            }
        });

        clearSearchButton.addActionListener(e -> {
            searchField.setText("");
            filterEntries();  // Clears filter
        });

        setVisible(true);
    }

    // Helper to style buttons with pastel blue
    private void styleButton(JButton button) {
        button.setBackground(PASTEL_BLUE);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
    }

    private void loadEntries() {
        try {
            List<JournalEntry> entries = fileHandler.loadEntries();  // FIXED: Use List, not ArrayList
            listModel.clear();
            fullListModel.clear();
            for (JournalEntry entry : entries) {
                fullListModel.addElement(entry);
                listModel.addElement(entry);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Failed to load entries: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Filter list by title
    private void filterEntries() {
        String searchText = searchField.getText().toLowerCase();
        listModel.clear();
        for (int i = 0; i < fullListModel.getSize(); i++) {
            JournalEntry entry = fullListModel.get(i);
            if (entry.getTitle().toLowerCase().contains(searchText)) {
                listModel.addElement(entry);
            }
        }
    }

    private void newEntry() {
        JournalEntry entry = new EntryEditor(this).showEditor(null);
        if (entry != null) {
            fullListModel.addElement(entry);
            listModel.addElement(entry);
            fileHandler.saveEntries(fullListModel.elements());  // Save full list
        }
    }

    private void editEntry() {
        JournalEntry selected = entryList.getSelectedValue();
        if (selected != null) {
            JournalEntry updated = new EntryEditor(this).showEditor(selected);
            if (updated != null) {
                // Update in full list
                int fullIndex = fullListModel.indexOf(selected);
                if (fullIndex != -1) {
                    fullListModel.set(fullIndex, updated);
                }
                // Update in visible list
                int visibleIndex = listModel.indexOf(selected);
                if (visibleIndex != -1) {
                    listModel.set(visibleIndex, updated);
                }
                fileHandler.saveEntries(fullListModel.elements());
            }
        }
    }

    private void deleteEntry() {
        JournalEntry selected = entryList.getSelectedValue();
        if (selected != null && JOptionPane.showConfirmDialog(this, "Delete entry '" + selected.getTitle() + "'?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            // Remove from full list
            fullListModel.removeElement(selected);
            // Remove from visible list
            listModel.removeElement(selected);  // FIXED: Was 'listList'
            fileHandler.saveEntries(fullListModel.elements());
        }
    }

    // Renderer for title + date display with pastel yellow background
    private static class EntryRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            if (value instanceof JournalEntry) {
                JournalEntry entry = (JournalEntry) value;
                setText(entry.getTitle() + " - " + entry.getDate().toString());
                // Set pastel yellow background for entries
                setBackground(PASTEL_YELLOW);
                setOpaque(true);
                if (isSelected) {
                    setBackground(PASTEL_BLUE);  // Selected: Pastel blue for contrast
                }
            }
            return this;
        }
    }
}