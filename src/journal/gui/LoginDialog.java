package journal.gui;

import journal.util.PasswordUtil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Password login dialog for securing the app.
 * Aesthetic update: Uses pastel theme colors and a clean panel layout.
 */
public class LoginDialog extends JDialog {
    private JPasswordField passwordField;
    private JButton loginButton;
    private PasswordUtil passwordUtil = new PasswordUtil();

    // Aesthetic Colors (Matching MainFrame)
    private static final Color PASTEL_PURPLE = Color.decode("#E6E6FA");  // Lavender for background
    private static final Color PASTEL_BLUE = Color.decode("#B0E0E6");     // Powder Blue for buttons

    public LoginDialog() {
        setTitle("VibeNote Login");
        setSize(320, 180); // Slightly larger
        setLocationRelativeTo(null);
        setModal(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Set Nimbus look and feel for aesthetics
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }
        SwingUtilities.updateComponentTreeUI(this);

        // --- Panel Setup ---
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(PASTEL_PURPLE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Center Panel for Fields (GridBagLayout for alignment)
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false); // Inherit background color

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        // 1. Password Label
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Password:"), gbc);

        // 2. Password Field
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        passwordField = new JPasswordField(15);
        passwordField.setBackground(Color.WHITE);
        passwordField.setBorder(BorderFactory.createLineBorder(PASTEL_BLUE, 1));
        formPanel.add(passwordField, gbc);

        // 3. Login Button (in a separate flow panel for centering)
        loginButton = new JButton("Login");
        styleButton(loginButton); // Apply aesthetic style

        // Add components to the main panel
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        JPanel buttonWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonWrapper.setOpaque(false);
        buttonWrapper.add(loginButton);
        mainPanel.add(buttonWrapper, BorderLayout.SOUTH);


        // --- Action Listener ---
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                attemptLogin();
            }
        });
        
        // Allow pressing Enter key to login
        getRootPane().setDefaultButton(loginButton);
        
        add(mainPanel);
        setVisible(true);
    }
    
    // Helper to style buttons with pastel blue
    private void styleButton(JButton button) {
        button.setBackground(PASTEL_BLUE);
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(100, 30));
    }
    
    // Separate login logic
    private void attemptLogin() {
        try {
            if (passwordUtil.verifyPassword(new String(passwordField.getPassword()))) {
                dispose();
                new MainFrame();
            } else {
                JOptionPane.showMessageDialog(LoginDialog.this, "Incorrect Password! Try 'password' if you haven't set one.", "Error", JOptionPane.ERROR_MESSAGE);
                passwordField.setText(""); // Clear field on failure
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(LoginDialog.this, "Login Failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}