package journal.gui;

import journal.util.PasswordUtil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Password login dialog for securing the app.
 */
public class LoginDialog extends JDialog {
    private JPasswordField passwordField;
    private JButton loginButton;
    private PasswordUtil passwordUtil = new PasswordUtil();

    public LoginDialog() {
        setTitle("Enter Password");
        setSize(300, 150);
        setLocationRelativeTo(null);
        setModal(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(2, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        passwordField = new JPasswordField(15);
        loginButton = new JButton("Login");

        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        panel.add(loginButton);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (passwordUtil.verifyPassword(new String(passwordField.getPassword()))) {
                        dispose();
                        new MainFrame();
                    } else {
                        JOptionPane.showMessageDialog(LoginDialog.this, "Incorrect Password!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(LoginDialog.this, "Login Failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        add(panel);
        setVisible(true);
    }
}