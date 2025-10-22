package journal.gui;

import journal.model.JournalEntry;

import javax.swing.*;
import javax.swing.text.AttributeSet;
import javax.swing.text.DefaultStyledDocument;
import javax.swing.text.Element;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Calendar;
import java.util.Date;

/**
 * Editor panel for new/edit entries with rich text formatting, custom title,
 * and mood emoji.
 * Extends JPanel for reusability.
 */
public class EntryEditor extends JPanel {
    private JTextPane textPane;
    private JTextField titleField; // For custom title
    private JComboBox<String> moodCombo; // NEW: Mood emoji selector
    private JComboBox<Integer> fontSizeCombo;
    private JToggleButton boldButton, italicButton, underlineButton;
    private JButton colorButton;
    private JButton saveButton;
    private JournalEntry editingEntry;
    private JFrame parentFrame;

    // NEW: Basic mood emojis
    private static final String[] MOOD_EMOJIS = { "", "😊 Happy", "😢 Sad", "😡 Angry", "❤️ Love", "🔥 Excited",
            "😴 Tired", "🌟 Great", "🤔 Thoughtful" };

    public EntryEditor(JFrame parent) { // Constructor stores parent
        parentFrame = parent;
        setLayout(new BorderLayout());
        editingEntry = null;

        // Title input panel
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.add(new JLabel("Title: "));
        titleField = new JTextField(40); // Wider for better UX
        titlePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10)); // Padding
        titlePanel.add(titleField);

        // NEW: Mood panel
        JPanel moodPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        moodPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 5, 10));
        moodPanel.add(new JLabel("Mood: "));
        moodCombo = new JComboBox<>(MOOD_EMOJIS);
        moodPanel.add(moodCombo);

        // Sub-panel for toolbar + editor (to avoid overlap with title/mood)
        JPanel editorPanel = new JPanel(new BorderLayout());

        // Toolbar for formatting
        JToolBar toolbar = new JToolBar();
        toolbar.setFloatable(false);

        boldButton = new JToggleButton("B");
        italicButton = new JToggleButton("I");
        underlineButton = new JToggleButton("U");
        colorButton = new JButton("Color");
        fontSizeCombo = new JComboBox<>(new Integer[] { 8, 10, 12, 14, 16, 18, 20, 24 });
        saveButton = new JButton("Save");

        boldButton.addActionListener(styleListener);
        italicButton.addActionListener(styleListener);
        underlineButton.addActionListener(styleListener);
        colorButton.addActionListener(colorListener);
        fontSizeCombo.addActionListener(fontSizeListener);
        saveButton.addActionListener(saveListener);

        toolbar.add(boldButton);
        toolbar.add(italicButton);
        toolbar.add(underlineButton);
        toolbar.addSeparator();
        toolbar.add(new JLabel("Size:"));
        toolbar.add(fontSizeCombo);
        toolbar.addSeparator();
        toolbar.add(colorButton);
        toolbar.add(Box.createHorizontalGlue());
        toolbar.add(saveButton);

        // Plain styled text pane
        textPane = new JTextPane();
        JScrollPane scrollPane = new JScrollPane(textPane);

        editorPanel.add(toolbar, BorderLayout.NORTH);
        editorPanel.add(scrollPane, BorderLayout.CENTER);

        // Stack title, mood, and editor vertically
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(titlePanel, BorderLayout.NORTH);
        topPanel.add(moodPanel, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH); // Title + Mood at top
        add(editorPanel, BorderLayout.CENTER); // Editor below
    }

    public JournalEntry showEditor(JournalEntry entry) {
        editingEntry = entry;
        if (entry != null) {
            titleField.setText(entry.getTitle()); // Load existing title
            // CHANGED: Use setDocument to load the StyledDocument
            textPane.setDocument(entry.getStyledContent());

            // NEW: Load mood emoji
            String emoji = entry.getMoodEmoji();
            moodCombo.setSelectedItem(emoji.isEmpty() ? "" : emoji + " " + getMoodLabel(emoji)); // Match display
            // ... inside showEditor(JournalEntry entry)
        } else {
            titleField.setText(""); // Clear for new
            // CHANGED: Create a new DefaultStyledDocument for new entry
            textPane.setDocument(new DefaultStyledDocument()); // <-- Used here
            moodCombo.setSelectedIndex(0); // Default: None
        }
        // ...
        JDialog dialog = new JDialog(parentFrame, entry != null ? "Edit Entry" : "New Entry", true);
        dialog.setSize(600, 550); // Taller for mood
        dialog.setLocationRelativeTo(parentFrame);
        dialog.setContentPane(this);
        dialog.setVisible(true);
        return editingEntry; // Updated if saved
    }

    // NEW: Helper to get label from emoji (for pre-fill)
    private String getMoodLabel(String emoji) {
        for (String mood : MOOD_EMOJIS) {
            if (mood.startsWith(emoji)) {
                return mood.substring(emoji.length() + 1); // e.g., "Happy"
            }
        }
        return "";
    }

    private ActionListener styleListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            int start = textPane.getSelectionStart();
            int end = textPane.getSelectionEnd();
            if (start == end) {
                end = start + 1;
            }
            StyledDocument doc = textPane.getStyledDocument();
            Element charElement = doc.getCharacterElement(start);
            AttributeSet currentAttrs = charElement.getAttributes();
            SimpleAttributeSet attrs = new SimpleAttributeSet(currentAttrs);
            if (e.getSource() == boldButton) {
                StyleConstants.setBold(attrs, boldButton.isSelected());
            } else if (e.getSource() == italicButton) {
                StyleConstants.setItalic(attrs, italicButton.isSelected());
            } else if (e.getSource() == underlineButton) {
                StyleConstants.setUnderline(attrs, underlineButton.isSelected());
            }
            doc.setCharacterAttributes(start, end - start, attrs, false);
        }
    };

    private ActionListener colorListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            Color color = JColorChooser.showDialog(EntryEditor.this, "Choose Text Color", Color.BLACK);
            if (color != null) {
                int start = textPane.getSelectionStart();
                int end = textPane.getSelectionEnd();
                if (start == end)
                    end = start + 1;
                StyledDocument doc = textPane.getStyledDocument();
                Element charElement = doc.getCharacterElement(start);
                AttributeSet currentAttrs = charElement.getAttributes();
                SimpleAttributeSet attrs = new SimpleAttributeSet(currentAttrs);
                StyleConstants.setForeground(attrs, color);
                doc.setCharacterAttributes(start, end - start, attrs, false);
            }
        }
    };

    private ActionListener fontSizeListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            Integer size = (Integer) fontSizeCombo.getSelectedItem();
            if (size != null) {
                int start = textPane.getSelectionStart();
                int end = textPane.getSelectionEnd();
                if (start == end)
                    end = start + 1;
                StyledDocument doc = textPane.getStyledDocument();
                Element charElement = doc.getCharacterElement(start);
                AttributeSet currentAttrs = charElement.getAttributes();
                SimpleAttributeSet attrs = new SimpleAttributeSet(currentAttrs);
                StyleConstants.setFontSize(attrs, size);
                doc.setCharacterAttributes(start, end - start, attrs, false);
            }
        }
    };

    private ActionListener saveListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            // CHANGED: Get the styled document
            StyledDocument styledContent = textPane.getStyledDocument();

            // Use plain text for emptiness check
            String plainContent = "";
            try {
                plainContent = styledContent.getText(0, styledContent.getLength());
            } catch (Exception ex) {
                // Should not happen in normal use
            }

            if (plainContent.trim().isEmpty()) {
                JOptionPane.showMessageDialog(EntryEditor.this, "Entry cannot be empty!", "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            String title = titleField.getText(); // Get custom title
            String moodEmoji = ""; // NEW: Get selected emoji
            String selectedMood = (String) moodCombo.getSelectedItem();
            if (selectedMood != null && !selectedMood.isEmpty() && !selectedMood.equals("")) {
                moodEmoji = selectedMood.substring(0, selectedMood.indexOf(" ")); // Extract emoji char
            }
            Date date = editingEntry != null ? editingEntry.getDate() : Calendar.getInstance().getTime();

            // CHANGED: Pass the StyledDocument instead of plain text
            editingEntry = new JournalEntry(date, styledContent, title, moodEmoji);
            ((JDialog) SwingUtilities.getWindowAncestor(EntryEditor.this)).dispose();
        }
    };
}