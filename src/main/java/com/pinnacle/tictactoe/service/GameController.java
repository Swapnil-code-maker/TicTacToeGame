package com.pinnacle.tictactoe.service;

import com.pinnacle.tictactoe.model.Board;
import com.pinnacle.tictactoe.model.Difficulty;
import com.pinnacle.tictactoe.model.GameMode;
import com.pinnacle.tictactoe.model.Mark;
import com.pinnacle.tictactoe.model.Move;
import com.pinnacle.tictactoe.model.Player;

/**
 * Orchestrates a single game session: owns the board, the two players,
 * turn order, and the running scoreboard. The UI layer talks to this
 * class exclusively and never manipulates the board directly.
 */
public class GameController {

    private final Board board;
    private final Player playerX;
    private final Player playerO;
    private final GameMode gameMode;

    private Mark currentTurn;
    private int drawCount;

    public GameController(GameMode gameMode, Difficulty difficulty) {
        this.board = new Board();
        this.gameMode = gameMode;
        this.playerX = new Player("Player X", Mark.X);
        this.playerO = (gameMode == GameMode.PLAYER_VS_COMPUTER)
                ? new ComputerPlayer("Computer", Mark.O, difficulty)
                : new Player("Player O", Mark.O);
        this.currentTurn = Mark.X;
        this.drawCount = 0;
    }

    public Board getBoard() {
        return board;
    }

    public Player getPlayerX() {
        return playerX;
    }

    public Player getPlayerO() {
        return playerO;
    }

    public GameMode getGameMode() {
        return gameMode;
    }

    public Mark getCurrentTurn() {
        return currentTurn;
    }

    public int getDrawCount() {
        return drawCount;
    }

    /**
     * @return true if it is currently the computer's turn to move
     */
    public boolean isComputerTurn() {
        return gameMode == GameMode.PLAYER_VS_COMPUTER
                && currentTurn == Mark.O
                && !isGameOver();
    }

    /**
     * Applies a move for the current player at the given cell, then
     * advances the turn if the move was legal.
     *
     * @return true if the move was applied
     */
    public boolean makeMove(int row, int col) {
        boolean applied = board.placeMark(row, col, currentTurn);
        if (applied) {
            switchTurn();
        }
        return applied;
    }

    /**
     * Asks the computer player (if present) to decide its next move.
     * Does not apply the move; the caller is responsible for calling {@link #makeMove}.
     */
    public Move getComputerMove() {
        if (playerO instanceof ComputerPlayer computerPlayer) {
            return computerPlayer.decideMove(board, Mark.X);
        }
        return null;
    }

    private void switchTurn() {
        currentTurn = (currentTurn == Mark.X) ? Mark.O : Mark.X;
    }

    public Mark checkWinner() {
        return board.checkWinner();
    }

    public boolean isDraw() {
        return board.isFull() && board.checkWinner() == Mark.EMPTY;
    }

    public boolean isGameOver() {
        return board.isGameOver();
    }

    /**
     * Updates the scoreboard based on the current board outcome.
     * Should be called exactly once after a game-ending move.
     */
    public void recordResult() {
        Mark winner = board.checkWinner();
        if (winner == Mark.X) {
            playerX.incrementScore();
        } else if (winner == Mark.O) {
            playerO.incrementScore();
        } else if (isDraw()) {
            drawCount++;
        }
    }

    /**
     * Clears the board and resets turn order for a fresh round,
     * keeping the accumulated scoreboard intact.
     */
    public void resetBoard() {
        board.reset();
        currentTurn = Mark.X;
    }

    /**
     * Resets the scoreboard back to zero for both players and draws.
     */
    public void resetScores() {
        playerX.resetScore();
        playerO.resetScore();
        drawCount = 0;
    }
}
