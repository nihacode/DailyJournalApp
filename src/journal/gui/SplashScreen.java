package journal.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Splash screen with fade-in animation for "VibeNote".
 */
public class SplashScreen extends JWindow {
    private JLabel titleLabel;
    private float alpha = 0.0f;
    private Timer timer;

    public SplashScreen() {
        setSize(400, 200);
        setLocationRelativeTo(null);
        setAlwaysOnTop(true);

        titleLabel = new JLabel("VibeNote", SwingConstants.CENTER); // CHANGED: Text to "VibeNote"
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLACK); // CHANGED: Black text for contrast against tiled background
        titleLabel.setOpaque(false);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(titleLabel, BorderLayout.CENTER);
        getContentPane().setBackground(null); // Transparent

        TiledBackgroundPanel splashContent = new TiledBackgroundPanel();
        splashContent.setLayout(new BorderLayout());
        splashContent.add(titleLabel, BorderLayout.CENTER);
        setContentPane(splashContent);

        // Make titleLabel semi-transparent if desired (optional)
        titleLabel.setOpaque(false);

        // Start fade-in animation
        timer = new Timer(50, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                alpha += 0.1f;
                if (alpha >= 1.0f) {
                    alpha = 1.0f;
                    timer.stop();
                    // Switch to login after 2 seconds
                    new Timer(2000, null).start();
                }
                repaint();
            }
        });
        timer.start();

        setVisible(true);
    }

    @Override
    public void paint(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
        super.paint(g2d);
    }

    // Method to close splash and open login (called externally)
    public void closeAndOpenLogin() {
        timer.stop();
        dispose();
        new LoginDialog();
    }
}