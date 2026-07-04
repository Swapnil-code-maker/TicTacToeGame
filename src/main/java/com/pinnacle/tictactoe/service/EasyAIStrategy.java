package com.pinnacle.tictactoe.service;

import com.pinnacle.tictactoe.model.Board;
import com.pinnacle.tictactoe.model.Mark;
import com.pinnacle.tictactoe.model.Move;

import java.util.List;
import java.util.Random;

/**
 * Easy difficulty AI. Selects a completely random legal move,
 * making it the simplest and most beatable opponent.
 */
public class EasyAIStrategy implements AIStrategy {

    private final Random random = new Random();

    @Override
    public Move findBestMove(Board board, Mark aiMark, Mark opponentMark) {
        List<int[]> emptyCells = board.getEmptyCells();
        if (emptyCells.isEmpty()) {
            return null;
        }
        int[] chosenCell = emptyCells.get(random.nextInt(emptyCells.size()));
        return new Move(chosenCell[0], chosenCell[1]);
    }
}
