package journal.gui;

import journal.model.JournalEntry;

import javax.swing.*;
import javax.swing.text.AttributeSet;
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
 * Editor panel for new/edit entries with rich text formatting and custom title.
 * Extends JPanel for reusability.
 */
public class EntryEditor extends JPanel {
    private JTextPane textPane;
    private JTextField titleField;  // For custom title
    private JComboBox<Integer> fontSizeCombo;
    private JToggleButton boldButton, italicButton, underlineButton;
    private JButton colorButton;
    private JButton saveButton;
    private JournalEntry editingEntry;
    private JFrame parentFrame;

    public EntryEditor(JFrame parent) {  // Constructor stores parent
        parentFrame = parent;
        setLayout(new BorderLayout());
        editingEntry = null;

        // Title input panel
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.add(new JLabel("Title: "));
        titleField = new JTextField(40);  // Wider for better UX
        titlePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));  // Padding
        titlePanel.add(titleField);

        // Sub-panel for toolbar + editor (to avoid overlap with title)
        JPanel editorPanel = new JPanel(new BorderLayout());

        // Toolbar for formatting
        JToolBar toolbar = new JToolBar();
        toolbar.setFloatable(false);

        boldButton = new JToggleButton("B");
        italicButton = new JToggleButton("I");
        underlineButton = new JToggleButton("U");
        colorButton = new JButton("Color");
        fontSizeCombo = new JComboBox<>(new Integer[]{8, 10, 12, 14, 16, 18, 20, 24});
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

        add(titlePanel, BorderLayout.NORTH);  // Title at very top
        add(editorPanel, BorderLayout.CENTER);  // Editor below

    }

    public JournalEntry showEditor(JournalEntry entry) {
        editingEntry = entry;
        if (entry != null) {
            titleField.setText(entry.getTitle());  // Load existing title
            textPane.setText(entry.getContent());
        } else {
            titleField.setText("");  // Clear for new
            textPane.setText("");
        }
        JDialog dialog = new JDialog(parentFrame, entry != null ? "Edit Entry" : "New Entry", true);
        dialog.setSize(600, 500);  // Wider/taller for title + content
        dialog.setLocationRelativeTo(parentFrame);
        dialog.setContentPane(this);
        dialog.setVisible(true);
        return editingEntry; // Updated if saved
    }

    private ActionListener styleListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            int start = textPane.getSelectionStart();
            int end = textPane.getSelectionEnd();
            if (start == end) {
                end = start + 1;
            }
            StyledDocument doc = textPane.getStyledDocument();  // FIXED: getStyledDocument (typo in previous)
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
                if (start == end) end = start + 1;
                StyledDocument doc = textPane.getStyledDocument();  // FIXED: getStyledDocument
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
                if (start == end) end = start + 1;
                StyledDocument doc = textPane.getStyledDocument();  // FIXED: getStyledDocument (was getStyledDocument in one spot)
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
            String content = textPane.getText();
            if (content.trim().isEmpty()) {
                JOptionPane.showMessageDialog(EntryEditor.this, "Entry cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String title = titleField.getText();  // Get custom title
            Date date = editingEntry != null ? editingEntry.getDate() : Calendar.getInstance().getTime();
            editingEntry = new JournalEntry(date, content, title);  // Pass title to constructor
            ((JDialog) SwingUtilities.getWindowAncestor(EntryEditor.this)).dispose();
        }
    };
}