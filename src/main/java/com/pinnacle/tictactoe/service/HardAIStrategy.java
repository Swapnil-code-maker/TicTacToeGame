package com.pinnacle.tictactoe.service;

import com.pinnacle.tictactoe.model.Board;
import com.pinnacle.tictactoe.model.Mark;
import com.pinnacle.tictactoe.model.Move;

import java.util.List;

/**
 * Hard difficulty AI. Uses the Minimax algorithm to exhaustively evaluate
 * every possible outcome, guaranteeing the computer never loses -
 * it will always win when possible or force a draw.
 */
public class HardAIStrategy implements AIStrategy {

    private static final int WIN_SCORE = 10;
    private static final int LOSS_SCORE = -10;
    private static final int DRAW_SCORE = 0;

    @Override
    public Move findBestMove(Board board, Mark aiMark, Mark opponentMark) {
        int bestScore = Integer.MIN_VALUE;
        Move bestMove = null;

        for (int[] cell : board.getEmptyCells()) {
            Board simulatedBoard = board.copy();
            simulatedBoard.placeMark(cell[0], cell[1], aiMark);

            int score = minimax(simulatedBoard, 0, false, aiMark, opponentMark);
            if (score > bestScore) {
                bestScore = score;
                bestMove = new Move(cell[0], cell[1]);
            }
        }
        return bestMove;
    }

    /**
     * Recursively scores every possible game outcome from the given board state.
     *
     * @param depth          current recursion depth, used to favor faster wins and slower losses
     * @param isMaximizing   true when evaluating the AI's turn, false for the opponent's turn
     */
    private int minimax(Board board, int depth, boolean isMaximizing, Mark aiMark, Mark opponentMark) {
        Mark winner = board.checkWinner();
        if (winner == aiMark) {
            return WIN_SCORE - depth;
        }
        if (winner == opponentMark) {
            return LOSS_SCORE + depth;
        }
        if (board.isFull()) {
            return DRAW_SCORE;
        }

        List<int[]> emptyCells = board.getEmptyCells();

        if (isMaximizing) {
            int bestScore = Integer.MIN_VALUE;
            for (int[] cell : emptyCells) {
                Board simulatedBoard = board.copy();
                simulatedBoard.placeMark(cell[0], cell[1], aiMark);
                bestScore = Math.max(bestScore, minimax(simulatedBoard, depth + 1, false, aiMark, opponentMark));
            }
            return bestScore;
        } else {
            int bestScore = Integer.MAX_VALUE;
            for (int[] cell : emptyCells) {
                Board simulatedBoard = board.copy();
                simulatedBoard.placeMark(cell[0], cell[1], opponentMark);
                bestScore = Math.min(bestScore, minimax(simulatedBoard, depth + 1, true, aiMark, opponentMark));
            }
            return bestScore;
        }
    }
}
