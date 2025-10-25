package journal.gui;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

/**
 * Custom panel that tiles a background image seamlessly across its bounds.
 * Updated for your doodle PNG at src/journal/resources/backgroung.png—assumes it's tileable.
 */
public class TiledBackgroundPanel extends JPanel {
    private BufferedImage backgroundImage;

    public TiledBackgroundPanel() {
        loadBackgroundImage();
    }

    private void loadBackgroundImage() {
        // try (InputStream is = getClass().getResourceAsStream("/journal/resources/background.png")) {
        // try (InputStream is = getClass().getResourceAsStream("/journal/resources/background2.png")) {
        // try (InputStream is = getClass().getResourceAsStream("/journal/resources/background3.png")) {
        try (InputStream is = getClass().getResourceAsStream("/journal/resources/background4.png")) {
            if (is != null) {
                backgroundImage = ImageIO.read(is);
                if (backgroundImage == null) {
                    // System.err.println("Warning: Could not read background.png—check file format.");
                    // System.err.println("Warning: Could not read background2.png—check file format.");
                    // System.err.println("Warning: Could not read background3.png—check file format.");
                    System.err.println("Warning: Could not read background4.png—check file format.");
                }
            } else {
                // System.err.println("Warning: background.png not found in /journal/resources/. Falling back to solid color.");
                // System.err.println("Warning: background2.png not found in /journal/resources/. Falling back to solid color.");
                // System.err.println("Warning: background3.png not found in /journal/resources/. Falling back to solid color.");
                System.err.println("Warning: background4.png not found in /journal/resources/. Falling back to solid color.");
                backgroundImage = null; // Fallback below
            }
        } catch (IOException e) {
            System.err.println("Error loading background image: " + e.getMessage());
            backgroundImage = null;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            Graphics2D g2d = (Graphics2D) g.create();
            // Enable antialiasing for smoother edges (optional, good for doodles)
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int panelWidth = getWidth();
            int panelHeight = getHeight();
            int imgWidth = backgroundImage.getWidth();
            int imgHeight = backgroundImage.getHeight();

            // Tile the image horizontally and vertically
            for (int x = 0; x < panelWidth; x += imgWidth) {
                for (int y = 0; y < panelHeight; y += imgHeight) {
                    g2d.drawImage(backgroundImage, x, y, imgWidth, imgHeight, this);
                }
            }
            g2d.dispose();
        } else {
            // Fallback: Solid pastel purple if image fails to load
            g.setColor(new Color(230, 230, 250)); // #E6E6FA
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}