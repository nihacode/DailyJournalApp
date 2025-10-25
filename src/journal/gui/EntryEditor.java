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
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Calendar;
import java.util.Date;
import javax.imageio.ImageIO;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 * Editor panel for new/edit entries with rich text formatting, custom title,
 * mood emoji, and image support.
 * Extends JPanel for reusability.
 * Aesthetic updates: Pastel blue background, yellow accents, pastel pink buttons.
 * NEW: Times New Roman font for all text components.
 */
public class EntryEditor extends JPanel {
    private JTextPane textPane;
    private JTextField titleField; // For custom title
    private JComboBox<String> moodCombo; // Mood emoji selector
    private JComboBox<Integer> fontSizeCombo;
    private JToggleButton boldButton, italicButton, underlineButton;
    private JButton colorButton;
    private JButton saveButton;
    private JournalEntry editingEntry;
    private JFrame parentFrame;

    // NEW: Image support
    private byte[] currentImageData;
    private String currentImageType;
    private JLabel imageLabel;
    private JButton addImageButton;

    // Aesthetic Colors
    private static final Color PASTEL_BLUE = Color.decode("#B0E0E6");    // Powder Blue for backgrounds
    private static final Color PASTEL_YELLOW = Color.decode("#FFFFE0");  // Light Yellow for accents
    private static final Color PASTEL_PINK = Color.decode("#FFB6C1");    // Pastel Pink for buttons
    private static final Color DARK_TEXT = Color.decode("#4B0082");      // Indigo for text contrast

    // NEW: Times New Roman font
    private static final Font TIMES_NEW_ROMAN = new Font("Times New Roman", Font.PLAIN, 12);
    private static final Font TIMES_NEW_ROMAN_BOLD = new Font("Times New Roman", Font.BOLD, 12);

    // Basic mood emojis
    private static final String[] MOOD_EMOJIS = { "", "😊 Happy", "😢 Sad", "😡 Angry", "❤️ Love", "🔥 Excited",
            "😴 Tired", "🌟 Great", "🤔 Thoughtful" };

    public EntryEditor(JFrame parent) { // Constructor stores parent
        parentFrame = parent;
        setLayout(new BorderLayout());
        setBackground(PASTEL_BLUE); // Main background
        editingEntry = null;

        // Title input panel
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(PASTEL_BLUE);
        JLabel titleLbl = new JLabel("Title: ");
        titleLbl.setForeground(DARK_TEXT);
        titleLbl.setFont(TIMES_NEW_ROMAN_BOLD);
        titlePanel.add(titleLbl);
        titleField = new JTextField(40); // Wider for better UX
        titleField.setBackground(Color.WHITE);
        titleField.setBorder(BorderFactory.createLineBorder(PASTEL_YELLOW, 1));
        titleField.setForeground(DARK_TEXT);
        titleField.setFont(TIMES_NEW_ROMAN);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10)); // Padding
        titlePanel.add(titleField);

        // Mood panel
        JPanel moodPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        moodPanel.setBackground(PASTEL_BLUE);
        moodPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 5, 10));
        JLabel moodLbl = new JLabel("Mood: ");
        moodLbl.setForeground(DARK_TEXT);
        moodLbl.setFont(TIMES_NEW_ROMAN_BOLD);
        moodPanel.add(moodLbl);
        moodCombo = new JComboBox<>(MOOD_EMOJIS);
        moodCombo.setBackground(Color.WHITE);
        moodCombo.setBorder(BorderFactory.createLineBorder(PASTEL_YELLOW, 1));
        moodCombo.setForeground(DARK_TEXT);
        moodCombo.setFont(TIMES_NEW_ROMAN);
        moodPanel.add(moodCombo);

        // Sub-panel for toolbar + editor (to avoid overlap with title/mood)
        JPanel editorPanel = new JPanel(new BorderLayout());
        editorPanel.setBackground(PASTEL_BLUE);

        // Toolbar for formatting
        JToolBar toolbar = new JToolBar();
        toolbar.setFloatable(false);
        toolbar.setBackground(PASTEL_YELLOW);
        toolbar.setBorder(BorderFactory.createLineBorder(PASTEL_BLUE, 1));

        boldButton = new JToggleButton("B");
        italicButton = new JToggleButton("I");
        underlineButton = new JToggleButton("U");
        colorButton = new JButton("Color");
        fontSizeCombo = new JComboBox<>(new Integer[] { 8, 10, 12, 14, 16, 18, 20, 24 });
        saveButton = new JButton("Save");

        // Style toggle buttons and color button with pastel pink
        stylePinkButton(boldButton);
        stylePinkButton(italicButton);
        stylePinkButton(underlineButton);
        stylePinkButton(colorButton);

        // Style font size combo
        fontSizeCombo.setBackground(Color.WHITE);
        fontSizeCombo.setBorder(BorderFactory.createLineBorder(PASTEL_YELLOW, 1));
        fontSizeCombo.setForeground(DARK_TEXT);
        fontSizeCombo.setFont(TIMES_NEW_ROMAN);

        // Style save button with pastel pink
        stylePinkButton(saveButton);

        boldButton.addActionListener(styleListener);
        italicButton.addActionListener(styleListener);
        underlineButton.addActionListener(styleListener);
        colorButton.addActionListener(colorListener);
        fontSizeCombo.addActionListener(fontSizeListener);
        saveButton.addActionListener(saveListener);

        // Add toolbar components
        toolbar.add(boldButton);
        toolbar.add(italicButton);
        toolbar.add(underlineButton);
        toolbar.addSeparator();
        JLabel sizeLabel = new JLabel("Size:");
        sizeLabel.setForeground(DARK_TEXT);
        sizeLabel.setFont(TIMES_NEW_ROMAN_BOLD);
        toolbar.add(sizeLabel);
        toolbar.add(fontSizeCombo);
        toolbar.addSeparator();
        toolbar.add(colorButton);
        toolbar.add(Box.createHorizontalGlue());
        toolbar.add(saveButton);

        // Plain styled text pane
        textPane = new JTextPane();
        textPane.setBackground(Color.WHITE);
        textPane.setBorder(BorderFactory.createLineBorder(PASTEL_YELLOW, 1));
        textPane.setForeground(DARK_TEXT);
        textPane.setFont(TIMES_NEW_ROMAN);
        JScrollPane scrollPane = new JScrollPane(textPane);
        scrollPane.setBackground(PASTEL_BLUE);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        editorPanel.add(toolbar, BorderLayout.NORTH);
        editorPanel.add(scrollPane, BorderLayout.CENTER);

        // NEW: Image panel
        JPanel imagePanel = new JPanel(new BorderLayout());
        imagePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        imagePanel.setBackground(PASTEL_YELLOW);

        imageLabel = new JLabel();
        imageLabel.setPreferredSize(new Dimension(200, 200));
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setVerticalAlignment(SwingConstants.CENTER);
        imageLabel.setBorder(BorderFactory.createLineBorder(PASTEL_BLUE, 1));
        imagePanel.add(imageLabel, BorderLayout.CENTER);

        addImageButton = new JButton("Add/Change Image");
        stylePinkButton(addImageButton);
        addImageButton.setFont(TIMES_NEW_ROMAN);
        addImageButton.addActionListener(addImageListener);
        imagePanel.add(addImageButton, BorderLayout.SOUTH);

        // Stack title, mood, and editor vertically
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(PASTEL_BLUE);
        topPanel.add(titlePanel, BorderLayout.NORTH);
        topPanel.add(moodPanel, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH); // Title + Mood at top
        add(editorPanel, BorderLayout.CENTER); // Editor below
        add(imagePanel, BorderLayout.SOUTH); // Image at bottom
    }

    // Helper to style buttons with pastel pink
    private void stylePinkButton(AbstractButton button) {
        button.setBackground(PASTEL_PINK);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(80, 30)); // Consistent size
        button.setFont(TIMES_NEW_ROMAN);
    }

    public JournalEntry showEditor(JournalEntry entry) {
        editingEntry = entry;
        currentImageData = null;
        currentImageType = null;
        if (entry != null) {
            titleField.setText(entry.getTitle()); // Load existing title
            // Use setDocument to load the StyledDocument
            textPane.setDocument(entry.getStyledContent());

            // Load mood emoji
            String emoji = entry.getMoodEmoji();
            moodCombo.setSelectedItem(emoji.isEmpty() ? "" : emoji + " " + getMoodLabel(emoji)); // Match display

            // NEW: Load image if present
            byte[] imgData = entry.getImageData();
            if (imgData != null) {
                try {
                    ByteArrayInputStream bais = new ByteArrayInputStream(imgData);
                    BufferedImage img = ImageIO.read(bais);
                    if (img != null) {
                        Image scaledImg = img.getScaledInstance(200, 200, Image.SCALE_SMOOTH);
                        imageLabel.setIcon(new ImageIcon(scaledImg));
                        currentImageData = imgData;
                        currentImageType = entry.getImageMimeType();
                    }
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Failed to load image: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            titleField.setText(""); // Clear for new
            // Create a new DefaultStyledDocument for new entry
            textPane.setDocument(new DefaultStyledDocument()); // <-- Used here
            moodCombo.setSelectedIndex(0); // Default: None
            imageLabel.setIcon(null); // No image
        }
        // ...
        JDialog dialog = new JDialog(parentFrame, entry != null ? "Edit Entry" : "New Entry", true);
        dialog.setSize(600, 650); // Taller for image
        dialog.setLocationRelativeTo(parentFrame);
        dialog.getContentPane().setBackground(PASTEL_BLUE); // Dialog background
        dialog.setContentPane(this);
        
        // Set Nimbus look and feel for aesthetics (consistent with other dialogs)
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }
        SwingUtilities.updateComponentTreeUI(dialog);
        
        dialog.setVisible(true);
        return editingEntry; // Updated if saved
    }

    // Helper to get label from emoji (for pre-fill)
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

    // NEW: Image selection listener
    private ActionListener addImageListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            JFileChooser chooser = new JFileChooser();
            chooser.setFileFilter(new FileNameExtensionFilter("Image Files", "jpg", "jpeg", "png", "gif", "bmp"));
            if (chooser.showOpenDialog(EntryEditor.this) == JFileChooser.APPROVE_OPTION) {
                File selectedFile = chooser.getSelectedFile();
                try {
                    currentImageData = Files.readAllBytes(selectedFile.toPath());
                    String fileName = selectedFile.getName().toLowerCase();
                    if (fileName.endsWith(".jpg") || fileName.endsWith(".jpeg")) {
                        currentImageType = "image/jpeg";
                    } else if (fileName.endsWith(".png")) {
                        currentImageType = "image/png";
                    } else if (fileName.endsWith(".gif")) {
                        currentImageType = "image/gif";
                    } else if (fileName.endsWith(".bmp")) {
                        currentImageType = "image/bmp";
                    }
                    BufferedImage img = ImageIO.read(selectedFile);
                    if (img != null) {
                        Image scaledImg = img.getScaledInstance(200, 200, Image.SCALE_SMOOTH);
                        imageLabel.setIcon(new ImageIcon(scaledImg));
                    } else {
                        JOptionPane.showMessageDialog(EntryEditor.this, "Invalid image file.", "Error", JOptionPane.ERROR_MESSAGE);
                        currentImageData = null;
                        currentImageType = null;
                        imageLabel.setIcon(null);
                    }
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(EntryEditor.this, "Failed to load image: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    currentImageData = null;
                    currentImageType = null;
                    imageLabel.setIcon(null);
                }
            }
        }
    };

    private ActionListener saveListener = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Get the styled document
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
            String moodEmoji = ""; // Get selected emoji
            String selectedMood = (String) moodCombo.getSelectedItem();
            if (selectedMood != null && !selectedMood.isEmpty() && !selectedMood.equals("")) {
                moodEmoji = selectedMood.substring(0, selectedMood.indexOf(" ")); // Extract emoji char
            }
            Date date = editingEntry != null ? editingEntry.getDate() : Calendar.getInstance().getTime();

            // NEW: Pass image data
            editingEntry = new JournalEntry(date, styledContent, title, moodEmoji, currentImageData, currentImageType);
            ((JDialog) SwingUtilities.getWindowAncestor(EntryEditor.this)).dispose();
        }
    };
}