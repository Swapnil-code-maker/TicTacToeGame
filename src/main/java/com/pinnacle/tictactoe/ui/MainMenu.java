package com.pinnacle.tictactoe.ui;

import com.pinnacle.tictactoe.model.Difficulty;
import com.pinnacle.tictactoe.model.GameMode;
import com.pinnacle.tictactoe.util.GameUtils;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

/**
 * The application's entry screen. Presents the main menu (New Game / Exit),
 * followed by game mode selection and, when applicable, difficulty
 * selection, using a {@link CardLayout} to switch between screens without
 * opening extra windows.
 */
public class MainMenu extends JFrame {

    private static final String CARD_MENU = "MENU";
    private static final String CARD_MODE = "MODE";
    private static final String CARD_DIFFICULTY = "DIFFICULTY";

    private final CardLayout cardLayout;
    private final JPanel cardPanel;

    public MainMenu() {
        super("Tic-Tac-Toe | Pinnacle Edition");

        this.cardLayout = new CardLayout();
        this.cardPanel = new JPanel(cardLayout);

        initializeFrame();
        cardPanel.add(buildMenuCard(), CARD_MENU);
        cardPanel.add(buildModeCard(), CARD_MODE);
        cardPanel.add(buildDifficultyCard(), CARD_DIFFICULTY);

        add(cardPanel);
        cardLayout.show(cardPanel, CARD_MENU);
    }

    private void initializeFrame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 440);
        setResizable(false);
        GameUtils.centerWindow(this);
        getContentPane().setBackground(GameUtils.BACKGROUND_COLOR);
    }

    private JPanel buildMenuCard() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(GameUtils.BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.setBackground(GameUtils.BACKGROUND_COLOR);

        JLabel titleLabel = new JLabel("TIC TAC TOE", SwingConstants.CENTER);
        titleLabel.setFont(GameUtils.TITLE_FONT);
        titleLabel.setForeground(GameUtils.SECONDARY_COLOR);

        JLabel subtitleLabel = new JLabel("Pinnacle Edition", SwingConstants.CENTER);
        subtitleLabel.setFont(GameUtils.STATUS_FONT);
        subtitleLabel.setForeground(GameUtils.PRIMARY_COLOR);

        titlePanel.add(titleLabel);
        titlePanel.add(subtitleLabel);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 1, 15, 15));
        buttonPanel.setBackground(GameUtils.BACKGROUND_COLOR);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        JButton newGameButton = GameUtils.createStyledButton("New Game", GameUtils.PRIMARY_COLOR, Color.WHITE);
        JButton exitButton = GameUtils.createStyledButton("Exit", GameUtils.ACCENT_COLOR, Color.WHITE);

        newGameButton.addActionListener((ActionEvent e) -> cardLayout.show(cardPanel, CARD_MODE));
        exitButton.addActionListener((ActionEvent e) -> System.exit(0));

        buttonPanel.add(newGameButton);
        buttonPanel.add(exitButton);

        JLabel footerLabel = new JLabel("Java Swing Desktop Application", SwingConstants.CENTER);
        footerLabel.setFont(GameUtils.STATUS_FONT);
        footerLabel.setForeground(GameUtils.SECONDARY_COLOR);

        panel.add(titlePanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);
        panel.add(footerLabel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel buildModeCard() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(GameUtils.BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JLabel headerLabel = new JLabel("Select Game Mode", SwingConstants.CENTER);
        headerLabel.setFont(GameUtils.HEADER_FONT);
        headerLabel.setForeground(GameUtils.SECONDARY_COLOR);

        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 15, 15));
        buttonPanel.setBackground(GameUtils.BACKGROUND_COLOR);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        JButton pvpButton = GameUtils.createStyledButton("Player vs Player", GameUtils.PRIMARY_COLOR, Color.WHITE);
        JButton pvcButton = GameUtils.createStyledButton("Player vs Computer", GameUtils.PRIMARY_COLOR, Color.WHITE);
        JButton backButton = GameUtils.createStyledButton("Back", GameUtils.SECONDARY_COLOR, Color.WHITE);

        pvpButton.addActionListener((ActionEvent e) -> startGame(GameMode.PLAYER_VS_PLAYER, Difficulty.EASY));
        pvcButton.addActionListener((ActionEvent e) -> cardLayout.show(cardPanel, CARD_DIFFICULTY));
        backButton.addActionListener((ActionEvent e) -> cardLayout.show(cardPanel, CARD_MENU));

        buttonPanel.add(pvpButton);
        buttonPanel.add(pvcButton);
        buttonPanel.add(backButton);

        panel.add(headerLabel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel buildDifficultyCard() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(GameUtils.BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JLabel headerLabel = new JLabel("Select Difficulty", SwingConstants.CENTER);
        headerLabel.setFont(GameUtils.HEADER_FONT);
        headerLabel.setForeground(GameUtils.SECONDARY_COLOR);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 12, 12));
        buttonPanel.setBackground(GameUtils.BACKGROUND_COLOR);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));

        JButton easyButton = GameUtils.createStyledButton("Easy", GameUtils.SUCCESS_COLOR, Color.WHITE);
        JButton mediumButton = GameUtils.createStyledButton("Medium", GameUtils.PRIMARY_COLOR, Color.WHITE);
        JButton hardButton = GameUtils.createStyledButton("Hard", GameUtils.ACCENT_COLOR, Color.WHITE);
        JButton backButton = GameUtils.createStyledButton("Back", GameUtils.SECONDARY_COLOR, Color.WHITE);

        easyButton.addActionListener((ActionEvent e) -> startGame(GameMode.PLAYER_VS_COMPUTER, Difficulty.EASY));
        mediumButton.addActionListener((ActionEvent e) -> startGame(GameMode.PLAYER_VS_COMPUTER, Difficulty.MEDIUM));
        hardButton.addActionListener((ActionEvent e) -> startGame(GameMode.PLAYER_VS_COMPUTER, Difficulty.HARD));
        backButton.addActionListener((ActionEvent e) -> cardLayout.show(cardPanel, CARD_MODE));

        buttonPanel.add(easyButton);
        buttonPanel.add(mediumButton);
        buttonPanel.add(hardButton);
        buttonPanel.add(backButton);

        panel.add(headerLabel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Hides the menu and opens a fresh {@link GameWindow} for the chosen configuration.
     */
    private void startGame(GameMode gameMode, Difficulty difficulty) {
        setVisible(false);
        GameWindow gameWindow = new GameWindow(gameMode, difficulty, this);
        gameWindow.setVisible(true);
    }

    /**
     * Called by {@link GameWindow} when the player chooses to return to the main menu.
     */
    public void returnToMenu() {
        cardLayout.show(cardPanel, CARD_MENU);
        setVisible(true);
    }
}
