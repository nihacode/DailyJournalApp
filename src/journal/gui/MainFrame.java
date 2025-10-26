// MainFrame.java
package journal.gui;

import journal.model.JournalEntry;
import journal.util.FileHandler;

import javax.swing.*;
import javax.swing.border.Border; // Import Border
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.util.List;

/**
 * Main application frame with entry list, new/edit/delete buttons, and search bar.
 * Aesthetic updates: Pastel purple background, pastel blue buttons, pastel yellow entry shades.
 * NEW: Times New Roman font for all text components.
 * UPDATED: Integrated TiledBackgroundPanel for seamless doodle PNG tiling.
 * FIXED: Full transparency for list and scroll pane to show tiled background behind entries area.
 * UPDATED: Increased padding and cell height for visible spacing between entries.
 * FIXED: Further increased external padding in EntryRenderer for more separation between yellow boxes,
 *        ensuring tiled background is visible in larger gaps (e.g., box1 [space with pattern] box2).
 * FIXED: Separated emoji display in EntryRenderer to use emoji-supporting font, ensuring visibility.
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
    private static final Color DARK_TEXT = Color.decode("#4B0082");       // Indigo for title text

    // NEW: Times New Roman font
    private static final Font TIMES_NEW_ROMAN = new Font("Times New Roman", Font.PLAIN, 18);
    private static final Font TIMES_NEW_ROMAN_BOLD = new Font("Times New Roman", Font.BOLD, 18);
    // NEW: Emoji-supporting font (cross-platform fallback)
    private static final Font EMOJI_FONT = new Font(Font.SANS_SERIF, Font.PLAIN, 16);

    public MainFrame() {
        setTitle("VibeNote");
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

        // UPDATED: Create tiled background panel and set it as content pane
        TiledBackgroundPanel contentPane = new TiledBackgroundPanel();
        contentPane.setLayout(new BorderLayout());  // Preserve your BorderLayout
        setContentPane(contentPane);

        // REMOVED: getContentPane().setBackground(PASTEL_PURPLE);

        // Search panel at top
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(PASTEL_PURPLE);  // Keep for readability, but set opaque false below
        JLabel searchLabel = new JLabel("Search by Title: ");
        searchLabel.setForeground(DARK_TEXT);
        searchLabel.setFont(TIMES_NEW_ROMAN_BOLD);
        searchPanel.add(searchLabel);
        searchField = new JTextField(20);
        searchField.setBackground(Color.WHITE);
        searchField.setBorder(BorderFactory.createLineBorder(PASTEL_BLUE, 1));
        searchField.setForeground(DARK_TEXT);
        searchField.setFont(TIMES_NEW_ROMAN);
        clearSearchButton = new JButton("Clear");
        searchPanel.add(searchField);
        searchPanel.add(clearSearchButton);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Style clear button to pastel blue
        styleButton(clearSearchButton);
        clearSearchButton.setFont(TIMES_NEW_ROMAN);

        listModel = new DefaultListModel<>();
        fullListModel = new DefaultListModel<>();  // Full backup
        loadEntries();

        entryList = new JList<>(listModel);
        entryList.setCellRenderer(new EntryRenderer());
        
        // FIXED: Make JList transparent to show tiled background behind entries
        entryList.setOpaque(false);
        entryList.setBackground(null);
        // UPDATED: Increased fixed cell height to accommodate larger padding/spacing
        entryList.setFixedCellHeight(100); // Increased from 80 to 100 to fit more padding
        
        entryList.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                editButton.setEnabled(!e.getValueIsAdjusting() && entryList.getSelectedValue() != null);
                deleteButton.setEnabled(!e.getValueIsAdjusting() && entryList.getSelectedValue() != null);
            }
        });

        JScrollPane scrollPane = new JScrollPane(entryList);
        scrollPane.setBackground(null);  // Transparent
        scrollPane.setBorder(BorderFactory.createEmptyBorder()); // Remove scroll pane border
        // FIXED: Make scroll pane and viewport transparent for full background visibility
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(PASTEL_PURPLE);  // Keep for readability, but set opaque false below
        newButton = new JButton("New Entry");
        editButton = new JButton("Edit");
        deleteButton = new JButton("Delete");

        // Style all buttons to pastel blue
        styleButton(newButton);
        styleButton(editButton);
        styleButton(deleteButton);
        newButton.setFont(TIMES_NEW_ROMAN);
        editButton.setFont(TIMES_NEW_ROMAN);
        deleteButton.setFont(TIMES_NEW_ROMAN);

        newButton.addActionListener(e -> newEntry());
        editButton.addActionListener(e -> editEntry());
        deleteButton.addActionListener(e -> deleteEntry());

        editButton.setEnabled(false);
        deleteButton.setEnabled(false);

        buttonPanel.add(newButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        // UPDATED: Layout: Add to contentPane instead of default add()
        contentPane.add(searchPanel, BorderLayout.NORTH);
        contentPane.add(scrollPane, BorderLayout.CENTER);
        contentPane.add(buttonPanel, BorderLayout.SOUTH);

        // UPDATED: Make top-level sub-panels transparent to show the tiled background through gaps
        searchPanel.setOpaque(false);
        buttonPanel.setOpaque(false);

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
            filterEntries();
        });

        // FIXED: Make the frame visible
        setVisible(true);
    }

    // Style buttons with pastel blue
    private void styleButton(JButton button) {
        button.setBackground(PASTEL_BLUE);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
    }

    private void loadEntries() {
        try {
            List<JournalEntry> entries = fileHandler.loadEntries();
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
        // The EntryEditor still passes a String content, which will be lost!
        // You MUST apply the fix from the previous suggestion (using StyledDocument) for rich text to work.
        JournalEntry entry = new EntryEditor(this).showEditor(null); 
        if (entry != null) {
            fullListModel.addElement(entry);
            listModel.addElement(entry);
            fileHandler.saveEntries(fullListModel.elements());  // Save full list
        }
    }

    private void editEntry() {
        // The EntryEditor still passes a String content, which will be lost!
        // You MUST apply the fix from the previous suggestion (using StyledDocument) for rich text to work.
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
            listModel.removeElement(selected);
            fileHandler.saveEntries(fullListModel.elements());
        }
    }

    // --- UPDATED EntryRenderer CLASS ---
    private static class EntryRenderer extends JPanel implements ListCellRenderer<JournalEntry> {
        private JPanel contentPanel;
        private JLabel emojiLabel;
        private JLabel titleDateLabel;
        // UPDATED: Increased internal padding for more space around text (top, left, bottom, right)
        private Border marginBorder = BorderFactory.createEmptyBorder(15, 20, 15, 20);
        private Border lineBorder = BorderFactory.createLineBorder(Color.GRAY, 2);

        public EntryRenderer() {
            setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
            setOpaque(false);  // Transparent to show tiled background in gaps

            contentPanel = new JPanel(new BorderLayout(10, 0));
            contentPanel.setBorder(BorderFactory.createCompoundBorder(lineBorder, marginBorder));
            // Start with transparent (non-selected default)
            contentPanel.setOpaque(false);

            emojiLabel = new JLabel();
            emojiLabel.setOpaque(false);
            emojiLabel.setFont(EMOJI_FONT);  // Emoji-specific font for visibility

            titleDateLabel = new JLabel();
            titleDateLabel.setForeground(DARK_TEXT); // Dark text for contrast
            titleDateLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
            titleDateLabel.setOpaque(false); // Transparent background for text

            contentPanel.add(emojiLabel, BorderLayout.WEST);
            contentPanel.add(titleDateLabel, BorderLayout.CENTER);

            // Add vertical glues for centering and transparent spacing
            add(Box.createVerticalGlue());
            add(contentPanel);
            add(Box.createVerticalGlue());
        }

        @Override
        public Component getListCellRendererComponent(JList<? extends JournalEntry> list, JournalEntry value, int index, boolean isSelected, boolean cellHasFocus) {
            // 1. Extract emoji and rest
            String emoji = value.getMoodEmoji();
            String rest = value.getTitle() + " - " + value.getDate().toString();
            emojiLabel.setText(emoji.isEmpty() ? "" : emoji);
            titleDateLabel.setText(rest);

            // 2. Handle backgrounds: Transparent for non-selected, solid blue for selected
            if (isSelected) {
                contentPanel.setOpaque(true);
                contentPanel.setBackground(PASTEL_BLUE); // Selected: Solid pastel blue for contrast
            } else {
                contentPanel.setOpaque(false); // Non-selected: Fully transparent to show tiled background
            }
            // Labels remain transparent in both cases

            return this;
        }
    }
}