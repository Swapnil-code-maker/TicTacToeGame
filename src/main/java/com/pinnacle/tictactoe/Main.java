package com.pinnacle.tictactoe;

import com.pinnacle.tictactoe.ui.MainMenu;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Application entry point. Configures the look and feel and launches
 * the main menu on the Swing Event Dispatch Thread.
 */
public final class Main {

    private Main() {
        // Entry-point class; prevent instantiation.
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            applySystemLookAndFeel();
            MainMenu mainMenu = new MainMenu();
            mainMenu.setVisible(true);
        });
    }

    /**
     * Attempts to use the host operating system's native look and feel for a
     * more polished appearance. Falls back to Swing's default silently if
     * the native look and feel cannot be loaded.
     */
    private static void applySystemLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Non-critical; the default cross-platform look and feel still works fine.
        }
    }
}
