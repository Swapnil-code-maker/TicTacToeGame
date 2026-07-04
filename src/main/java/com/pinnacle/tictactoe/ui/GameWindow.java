package com.pinnacle.tictactoe.ui;

import com.pinnacle.tictactoe.model.Difficulty;
import com.pinnacle.tictactoe.model.GameMode;
import com.pinnacle.tictactoe.model.Mark;
import com.pinnacle.tictactoe.model.Move;
import com.pinnacle.tictactoe.service.GameController;
import com.pinnacle.tictactoe.service.SoundManager;
import com.pinnacle.tictactoe.util.GameUtils;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

/**
 * The main gameplay screen: renders the 3x3 board, the scoreboard, the
 * status bar, and the control buttons. Delegates every rule decision to
 * {@link GameController} and only concerns itself with presentation.
 */
public class GameWindow extends JFrame {

    private static final int BOARD_SIZE = 3;
    private static final int COMPUTER_MOVE_DELAY_MS = 500;

    private final GameController gameController;
    private final SoundManager soundManager;
    private final MainMenu mainMenu;

    private final JButton[][] boardButtons;
    private final JLabel statusLabel;
    private final JLabel scoreXLabel;
    private final JLabel scoreOLabel;
    private final JLabel scoreDrawLabel;

    public GameWindow(GameMode gameMode, Difficulty difficulty, MainMenu mainMenu) {
        super("Tic-Tac-Toe | " + formatModeName(gameMode));

        this.mainMenu = mainMenu;
        this.gameController = new GameController(gameMode, difficulty);
        this.soundManager = new SoundManager();
        this.boardButtons = new JButton[BOARD_SIZE][BOARD_SIZE];
        this.statusLabel = new JLabel();
        this.scoreXLabel = new JLabel();
        this.scoreOLabel = new JLabel();
        this.scoreDrawLabel = new JLabel();

        initializeFrame();
        add(buildScoreboardPanel(), BorderLayout.NORTH);
        add(buildBoardArea(), BorderLayout.CENTER);
        add(buildControlPanel(), BorderLayout.SOUTH);

        updateScoreboard();
        updateStatus();
    }

    private static String formatModeName(GameMode gameMode) {
        return gameMode == GameMode.PLAYER_VS_PLAYER ? "Player vs Player" : "Player vs Computer";
    }

    private void initializeFrame() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(560, 700);
        setResizable(false);
        setLayout(new BorderLayout());
        GameUtils.centerWindow(this);
        getContentPane().setBackground(GameUtils.BACKGROUND_COLOR);
    }

    private JPanel buildScoreboardPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 3, 10, 10));
        panel.setBackground(GameUtils.SECONDARY_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        configureScoreLabel(scoreXLabel, GameUtils.X_COLOR);
        configureScoreLabel(scoreDrawLabel, Color.WHITE);
        configureScoreLabel(scoreOLabel, GameUtils.O_COLOR);

        panel.add(scoreXLabel);
        panel.add(scoreDrawLabel);
        panel.add(scoreOLabel);

        return panel;
    }

    private void configureScoreLabel(JLabel label, Color foreground) {
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setFont(GameUtils.HEADER_FONT);
        label.setForeground(foreground);
    }

    private JPanel buildBoardArea() {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(GameUtils.BACKGROUND_COLOR);

        JPanel boardContainer = new JPanel(new BorderLayout());
        boardContainer.setBackground(GameUtils.BACKGROUND_COLOR);
        boardContainer.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
        boardContainer.add(buildBoardGrid(), BorderLayout.CENTER);

        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBackground(GameUtils.BACKGROUND_COLOR);
        statusPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 5, 0));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        statusLabel.setFont(GameUtils.HEADER_FONT);
        statusLabel.setForeground(GameUtils.SECONDARY_COLOR);
        statusPanel.add(statusLabel, BorderLayout.CENTER);

        wrapper.add(boardContainer, BorderLayout.CENTER);
        wrapper.add(statusPanel, BorderLayout.SOUTH);

        return wrapper;
    }

    private JPanel buildBoardGrid() {
        JPanel boardPanel = new JPanel(new GridLayout(BOARD_SIZE, BOARD_SIZE, 8, 8));
        boardPanel.setBackground(GameUtils.SECONDARY_COLOR);
        boardPanel.setBorder(BorderFactory.createLineBorder(GameUtils.SECONDARY_COLOR, 4));

        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                JButton cellButton = createCellButton(row, col);
                boardButtons[row][col] = cellButton;
                boardPanel.add(cellButton);
            }
        }
        return boardPanel;
    }

    private JButton createCellButton(int row, int col) {
        JButton button = new JButton();
        button.setFont(GameUtils.BOARD_FONT);
        button.setBackground(Color.WHITE);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorder(BorderFactory.createLineBorder(GameUtils.SECONDARY_COLOR, 2));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.addActionListener((ActionEvent e) -> handleCellClick(row, col));
        return button;
    }

    private JPanel buildControlPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 4, 10, 10));
        panel.setBackground(GameUtils.BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        JButton restartButton = GameUtils.createStyledButton("Restart", GameUtils.PRIMARY_COLOR, Color.WHITE);
        JButton resetScoreButton = GameUtils.createStyledButton("Reset Score", GameUtils.SUCCESS_COLOR, Color.WHITE);
        JButton menuButton = GameUtils.createStyledButton("Main Menu", GameUtils.SECONDARY_COLOR, Color.WHITE);
        JButton exitButton = GameUtils.createStyledButton("Exit", GameUtils.ACCENT_COLOR, Color.WHITE);

        restartButton.addActionListener((ActionEvent e) -> restartGame());
        resetScoreButton.addActionListener((ActionEvent e) -> resetScores());
        menuButton.addActionListener((ActionEvent e) -> goToMainMenu());
        exitButton.addActionListener((ActionEvent e) -> System.exit(0));

        panel.add(restartButton);
        panel.add(resetScoreButton);
        panel.add(menuButton);
        panel.add(exitButton);

        return panel;
    }

    private void handleCellClick(int row, int col) {
        if (gameController.isGameOver() || gameController.isComputerTurn()) {
            return;
        }
        processMove(row, col);
    }

    private void processMove(int row, int col) {
        boolean moved = gameController.makeMove(row, col);
        if (!moved) {
            return;
        }
        soundManager.playClickSound();
        refreshCell(row, col);

        if (handleGameEndIfApplicable()) {
            return;
        }

        updateStatus();

        if (gameController.isComputerTurn()) {
            triggerComputerMove();
        }
    }

    /**
     * Schedules the computer's move on a short delay so the human player
     * can perceive the turn change, then applies it on the Event Dispatch Thread.
     */
    private void triggerComputerMove() {
        setBoardEnabled(false);
        statusLabel.setText("Computer is thinking...");

        Timer timer = new Timer(COMPUTER_MOVE_DELAY_MS, e -> {
            Move move = gameController.getComputerMove();
            if (move != null) {
                applyComputerMove(move);
            }
            if (!gameController.isGameOver()) {
                setBoardEnabled(true);
            }
        });
        timer.setRepeats(false);
        timer.start();
    }

    private void applyComputerMove(Move move) {
        boolean moved = gameController.makeMove(move.row(), move.col());
        if (!moved) {
            return;
        }
        soundManager.playClickSound();
        refreshCell(move.row(), move.col());

        if (handleGameEndIfApplicable()) {
            return;
        }
        updateStatus();
    }

    /**
     * Checks whether the last move ended the game (win or draw) and, if so,
     * updates the scoreboard, status bar, and shows the appropriate dialog.
     *
     * @return true if the game has ended
     */
    private boolean handleGameEndIfApplicable() {
        Mark winner = gameController.checkWinner();
        if (winner != Mark.EMPTY) {
            gameController.recordResult();
            updateScoreboard();
            disableAllCells();
            soundManager.playWinSound();
            String winnerName = resolvePlayerName(winner);
            statusLabel.setText(winnerName + " Wins!");
            promptPostGameChoice(winnerName + " wins the game!");
            return true;
        }
        if (gameController.isDraw()) {
            gameController.recordResult();
            updateScoreboard();
            disableAllCells();
            statusLabel.setText("It's a Draw!");
            promptPostGameChoice("The game ended in a draw.");
            return true;
        }
        return false;
    }

    private String resolvePlayerName(Mark mark) {
        return (mark == Mark.X) ? gameController.getPlayerX().getName() : gameController.getPlayerO().getName();
    }

    private void promptPostGameChoice(String message) {
        int choice = JOptionPane.showOptionDialog(
                this,
                message,
                "Game Over",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                new Object[]{"Play Again", "Main Menu"},
                "Play Again"
        );
        if (choice == JOptionPane.YES_OPTION) {
            restartGame();
        } else {
            goToMainMenu();
        }
    }

    private void refreshCell(int row, int col) {
        Mark mark = gameController.getBoard().getMark(row, col);
        JButton button = boardButtons[row][col];
        button.setText(mark == Mark.EMPTY ? "" : mark.name());
        button.setForeground(mark == Mark.X ? GameUtils.X_COLOR : GameUtils.O_COLOR);
        button.setEnabled(false);
    }

    private void disableAllCells() {
        for (JButton[] row : boardButtons) {
            for (JButton button : row) {
                button.setEnabled(false);
            }
        }
    }

    private void setBoardEnabled(boolean enabled) {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (gameController.getBoard().isCellEmpty(row, col)) {
                    boardButtons[row][col].setEnabled(enabled);
                }
            }
        }
    }

    private void updateStatus() {
        if (gameController.isGameOver()) {
            return;
        }
        String currentPlayerName = resolvePlayerName(gameController.getCurrentTurn());
        statusLabel.setText(currentPlayerName + "'s Turn (" + gameController.getCurrentTurn().name() + ")");
    }

    private void updateScoreboard() {
        scoreXLabel.setText(gameController.getPlayerX().getName() + ": " + gameController.getPlayerX().getScore());
        scoreOLabel.setText(gameController.getPlayerO().getName() + ": " + gameController.getPlayerO().getScore());
        scoreDrawLabel.setText("Draws: " + gameController.getDrawCount());
    }

    private void restartGame() {
        gameController.resetBoard();
        for (JButton[] row : boardButtons) {
            for (JButton button : row) {
                button.setText("");
                button.setEnabled(true);
            }
        }
        updateStatus();
    }

    private void resetScores() {
        gameController.resetScores();
        updateScoreboard();
    }

    private void goToMainMenu() {
        dispose();
        mainMenu.returnToMenu();
    }
}
