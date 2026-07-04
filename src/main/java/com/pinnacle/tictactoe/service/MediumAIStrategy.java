package com.pinnacle.tictactoe.service;

import com.pinnacle.tictactoe.model.Board;
import com.pinnacle.tictactoe.model.Mark;
import com.pinnacle.tictactoe.model.Move;

import java.util.List;
import java.util.Random;

/**
 * Medium difficulty AI. Applies basic strategy: take a winning move if
 * available, otherwise block the opponent's winning move, otherwise
 * fall back to a random legal move.
 */
public class MediumAIStrategy implements AIStrategy {

    private final Random random = new Random();

    @Override
    public Move findBestMove(Board board, Mark aiMark, Mark opponentMark) {
        Move winningMove = findImmediateWin(board, aiMark);
        if (winningMove != null) {
            return winningMove;
        }

        Move blockingMove = findImmediateWin(board, opponentMark);
        if (blockingMove != null) {
            return blockingMove;
        }

        List<int[]> emptyCells = board.getEmptyCells();
        if (emptyCells.isEmpty()) {
            return null;
        }
        int[] chosenCell = emptyCells.get(random.nextInt(emptyCells.size()));
        return new Move(chosenCell[0], chosenCell[1]);
    }

    /**
     * Looks for a single move that would immediately complete a line for the given mark.
     */
    private Move findImmediateWin(Board board, Mark mark) {
        for (int[] cell : board.getEmptyCells()) {
            Board simulatedBoard = board.copy();
            simulatedBoard.placeMark(cell[0], cell[1], mark);
            if (simulatedBoard.checkWinner() == mark) {
                return new Move(cell[0], cell[1]);
            }
        }
        return null;
    }
}
