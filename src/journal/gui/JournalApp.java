//MAIN ENTRY POINT

package journal.gui;

import javax.swing.SwingUtilities;  // ADD THIS LINE

/**
 * Main entry point: Starts splash screen.
 */
public class JournalApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SplashScreen splash = new SplashScreen();
            // Simulate delay for animation, then open login
            new java.util.Timer().schedule(new java.util.TimerTask() {
                @Override
                public void run() {
                    splash.closeAndOpenLogin();
                }
            }, 3000); // Total 3s splash
        });
    }
}