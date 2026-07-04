package com.pinnacle.tictactoe.util;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Window;

/**
 * Central place for shared UI constants (colors, fonts) and small
 * reusable helper methods, keeping visual styling consistent across
 * every screen of the application.
 */
public final class GameUtils {

    public static final Color PRIMARY_COLOR = new Color(41, 128, 185);
    public static final Color SECONDARY_COLOR = new Color(44, 62, 80);
    public static final Color ACCENT_COLOR = new Color(231, 76, 60);
    public static final Color SUCCESS_COLOR = new Color(39, 174, 96);
    public static final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    public static final Color X_COLOR = new Color(41, 128, 185);
    public static final Color O_COLOR = new Color(231, 76, 60);

    public static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 32);
    public static final Font HEADER_FONT = new Font("Segoe UI", Font.BOLD, 20);
    public static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font BOARD_FONT = new Font("Segoe UI", Font.BOLD, 60);
    public static final Font STATUS_FONT = new Font("Segoe UI", Font.PLAIN, 14);

    private GameUtils() {
        // Utility class; prevent instantiation.
    }

    /**
     * Centers the given window relative to the screen.
     */
    public static void centerWindow(Window window) {
        window.setLocationRelativeTo(null);
    }

    /**
     * Builds a consistently styled button used throughout the menus and controls.
     */
    public static JButton createStyledButton(String text, Color background, Color foreground) {
        JButton button = new JButton(text);
        button.setFont(BUTTON_FONT);
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(180, 45));
        button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        return button;
    }
}
